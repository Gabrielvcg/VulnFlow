package com.vulnflow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.vulnflow.asset.Asset;
import com.vulnflow.asset.AssetRepository;
import com.vulnflow.asset.AssetType;
import com.vulnflow.ui.auth.*;
import com.vulnflow.ui.scan.*;
import com.vulnflow.ui.target.*;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest(properties = {"vulnflow.security.api-key.value=test-api-key", "vulnflow.worker.enabled=false",
        "vulnflow.ui.enabled=false", "vulnflow.ui.scans-enabled=true", "vulnflow.ui.queue-capacity=1"})
@Testcontainers
class UiScanAdmissionIT {
    @Container @ServiceConnection
    static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:16.16-alpine3.24@sha256:f2f98726820d0342055351c6e9d36e705f5bfffb3dd53ff556325114b08afb6d");
    @Autowired UiUserRepository users;
    @Autowired UiTargetRepository targets;
    @Autowired AssetRepository assets;
    @Autowired UiAgentRepository agents;
    @Autowired UiScanRequestService service;
    @Autowired UiScanRequestRepository requests;
    @Autowired JdbcTemplate jdbc;
    @Autowired PlatformTransactionManager transactionManager;
    @Autowired UiAdmissionLock admissionLock;

    @Test
    void onlySelectedAgentCanClaimAndRecoveryKeepsRouting() {
        UiUser user = user();
        var request = service.create(target(user).getId(), principal(user), "admission-test");
        var health = new UiScanRequestService.Heartbeat("IDLE", null, null, 0, 0, 0, 2_000_000_000L, null);
        assertThat(service.claim("other-agent", health)).isNull();
        assertThat(service.claim("admission-test", health).requestId()).isEqualTo(request.id());
        jdbc.update("UPDATE ui_scan_requests SET claim_expires_at=now()-interval '1 minute' WHERE id=?", request.id());
        assertThat(service.claim("other-agent", health)).isNull();
        assertThat(service.claim("admission-test", health).requestId()).isEqualTo(request.id());
    }

    @Test
    void lowDiskAgentCannotClaimExistingRequest() {
        UiUser user = user();
        var request = service.create(target(user).getId(), principal(user), "admission-test");
        var lowDisk = new UiScanRequestService.Heartbeat("IDLE", null, null, 0, 0, 0, 1, null);
        assertThat(service.claim("admission-test", lowDisk)).isNull();
        assertThat(requests.findById(request.id()).orElseThrow().getStatus()).isEqualTo(UiScanRequestStatus.REQUESTED);
    }

    @Test
    void admissionWaitsForAnotherTransactionsLock() throws Exception {
        UiUser user = user();
        UUID targetId = target(user).getId();
        var executor = Executors.newSingleThreadExecutor();
        CountDownLatch started = new CountDownLatch(1);
        try {
            Future<?> pending = new TransactionTemplate(transactionManager).execute(transaction -> {
                admissionLock.acquire();
                Future<?> submitted = executor.submit(() -> {
                    started.countDown();
                    return service.create(targetId, principal(user));
                });
                try {
                    assertThat(started.await(5, TimeUnit.SECONDS)).isTrue();
                    assertThatThrownBy(() -> submitted.get(300, TimeUnit.MILLISECONDS))
                            .isInstanceOf(TimeoutException.class);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(exception);
                }
                return submitted;
            });
            pending.get(10, TimeUnit.SECONDS);
            assertThat(requests.count()).isEqualTo(1);
        } finally {
            executor.shutdownNow();
        }
    }

    @BeforeEach
    void clearRequestsAndRefreshAgent() {
        jdbc.update("DELETE FROM ui_audit_events");
        requests.deleteAll();
        agents.deleteAll();
        UiAgent agent = new UiAgent("admission-test");
        agent.heartbeat("IDLE", null, 0, 0, 0, 2_000_000_000L, null);
        agents.save(agent);
    }

    @Test
    void concurrentUsersCannotExceedGlobalCapacity() throws Exception {
        UiUser first = user();
        UiUser second = user();
        List<Boolean> accepted = race(target(first).getId(), principal(first), target(second).getId(), principal(second));
        assertThat(accepted).containsExactlyInAnyOrder(true, false);
        assertThat(requests.count()).isEqualTo(1);
    }

    @Test
    void concurrentRequestsFromOneUserCannotBothBeAccepted() throws Exception {
        UiUser user = user();
        List<Boolean> accepted = race(target(user).getId(), principal(user), target(user).getId(), principal(user));
        assertThat(accepted).containsExactlyInAnyOrder(true, false);
        assertThat(requests.count()).isEqualTo(1);
    }

    private List<Boolean> race(UUID firstTarget, UiPrincipal first, UUID secondTarget, UiPrincipal second) throws Exception {
        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch start = new CountDownLatch(1);
        var executor = Executors.newFixedThreadPool(2);
        try {
            Future<Boolean> a = executor.submit(() -> submit(firstTarget, first, ready, start));
            Future<Boolean> b = executor.submit(() -> submit(secondTarget, second, ready, start));
            assertThat(ready.await(10, TimeUnit.SECONDS)).isTrue();
            start.countDown();
            return List.of(a.get(15, TimeUnit.SECONDS), b.get(15, TimeUnit.SECONDS));
        } finally {
            start.countDown();
            executor.shutdownNow();
        }
    }

    private boolean submit(UUID target, UiPrincipal principal, CountDownLatch ready, CountDownLatch start) throws Exception {
        ready.countDown();
        start.await();
        try {
            service.create(target, principal);
            return true;
        } catch (ScanRequestRejectedException expected) {
            return false;
        }
    }

    private UiUser user() {
        return users.save(new UiUser(UUID.randomUUID().toString(), "unused-test-hash", UiRole.OPERATOR, false));
    }

    private UiTarget target(UiUser user) {
        String reference = "test:" + UUID.randomUUID();
        Asset asset = assets.save(new Asset("test", AssetType.CONTAINER_IMAGE, reference));
        return targets.save(new UiTarget("test", reference, asset, user));
    }

    private UiPrincipal principal(UiUser user) {
        return new UiPrincipal(user.getId(), user.getUsername(), user.getRole(), false);
    }
}
