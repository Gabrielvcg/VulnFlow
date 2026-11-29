# Changelog

## Unreleased

- Security patch: update Tomcat, Jackson, Netty, Commons Lang and Agent Logback; refresh pinned Java/Node/Nginx/Trivy container bases and upgrade PostgreSQL within major version 16 to 16.16. Validate the same PostgreSQL image in integration tests. Stage PostgreSQL separately from the existing application images and follow the documented catalog, backup, isolated-restore and health gates.
- Patch frontend build/test dependencies and transitive lockfile advisories without changing application UI behavior.
- Require the documented index/extension/collation checks and private backup/restore evidence before the PostgreSQL security promotion.

- Disable implicit fallback logout and retain default CSRF protection outside the API chains; keep the UI XSRF cookie HttpOnly while delivering its token through the existing JSON endpoint.

- Align the prior reconciliation integration assertion with accepted-upload fencing: post-association agent failure notifications reject both retained and unrelated tokens while preserving the original terminal failure.

- Keep prepared uploads as identity-based internal carriers rather than array-valued records, and make long arithmetic explicit in dashboard regression fixtures.

- Gate reviewed delivery on V10-to-V11 PostgreSQL migration/constraints, reservation rollback and claim recovery, disposable backup restoration and explicitly required CI suites; retain the verified Lambda JAR/checksum for controlled AWS promotion.

- Patch: acknowledge accepted command-upload retries using the original token, asset and validated content hash; pin pending upload identity and execution ownership, reconcile uncertain registration through read-only lookups, and preserve stale-agent fences without retaining an active lease. Add nullable upload reservation columns in V11.

- Patch: accept legal JSON media type parameters through Spring MediaType parsing; retain supported structured JSON suffixes and the existing unsupported-report error before registration.

- Project asset scan history from page-batched AWS summaries when available, preserving local receipt/identity metadata and pagination without persisting remote completion into PostgreSQL.
- Persist new AWS reports exceeding the finding limit as permanent INVALID_REPORT failures before acknowledgement; preserve finalized/conflicting results and retry failure writes that encounter a matching incomplete result.
- Patch: retain uploaded AWS reports when registration throws and its commit outcome is uncertain; clean up only uploads confirmed as unowned duplicates, preserving the original exception. Add modeled regression coverage and document orphan retention costs.
- Aggregate dashboard local fallback counts with the existing bulk count per severity, excluding scans with AWS summaries while preserving selection, exact long totals and empty-window behavior.
- Pace DynamoDB summary BatchGet unprocessed-key retries with bounded exponential full jitter, keeping three attempts per batch and propagating interrupted waits as transient failures with the interrupt flag restored.
- Materialize AWS console finding views only for the selected page after filtering and stable full sorting; preserve exact totals and reader traversal without a heap or new pagination policy.
- Require a completed DynamoDB scan marker on every findings page, including blank and continuation cursors, with strongly consistent summary reads and cursor validation before storage access.
- Resolve request finding context inside the authorized service transaction so the selected image loads in production.
- Open a request's exact result in Findings, sort stored findings by descending risk across pages, and use available Trivy CVSS scores for newly ingested risk values.
- Replace the synthetic public scan fixture with a read-only snapshot of a completed `debian:11-slim` AWS execution and a searchable set of real DynamoDB findings ordered from `CRITICAL` through `UNKNOWN`.
- Give the production Agent a dedicated read-only Docker configuration for scanning private GHCR images without sharing the host Docker login or socket.
- Keep the Agent credential directory traversable for deployment validation while preventing directory listing and retaining mode `600` on the credential file.
- Present executable targets and result assets as one image catalog in the console while preserving their separate persistence responsibilities.
- Resolve and relink the matching asset atomically whenever an administrator registers or changes an image reference.
- Replace the 10,000-item in-memory findings search with database pagination and bounded DynamoDB cursor batches, avoiding repeated summary reads after the first batch.
- Use the public personal email identity for all new repository commits.
- Load each result's image metadata with the paginated scan query so the production Results screen does not fail after the persistence session closes.
- Cover authenticated result listing with PostgreSQL integration testing.

## 0.4.28 - 2026-09-16

- List every ingested result independently of console scan requests and link images to their complete history.
- Search findings within any result by image, CVE, package, title, and severity.
- Calculate current posture from the latest result per image instead of double-counting historical scans.
- Resolve AWS-backed result status in the asset inventory and remove known synthetic portfolio smoke-test records.

## 0.4.27 - 2026-09-16

- Authorize remote scans from the API catalog without a duplicate Agent allowlist; permit empty local recurring schedules.
- Add explicit Agent selection and a Launch scan button, keeping registration separate from recurring scans.
- Persist request routing across claim recovery and enforce capacity at claim time.
- Renew command leases during long Trivy scans and terminate CLI options before image references.
- Document the server trust boundary, private registry access, and additive V8 rollout.

## 0.4.26 - 2026-09-14

- Show severity totals and labeled bars without requiring hover.
- Display failed scan termination honestly and explain missing results.
- Add a completed-scan selector and AWS cursor navigation to Findings.
- Explain historical publication failures and disabled test targets.

## 0.4.25 - 2026-09-14

- Keep login form controls inside the panel at wide and zoomed-out desktop dimensions.
- Draw one continuous execution line through every step in each architecture zone.
- Add browser regression coverage for login containment and architecture-line rendering.

## 0.4.24 - 2026-09-14

- Replace the oversimplified public pipeline with three execution zones that show the API, Agent, Trivy, PostgreSQL outbox, and AWS processing path accurately.
- Rename ambiguous replay stages to describe the actual Agent upload, SQS/Lambda processing, and DynamoDB result persistence.
- Widen and rebalance the evidence layout on desktop and very large viewports while retaining the stacked mobile presentation.

## 0.4.23 - 2026-09-06

- Serialize console admission checks and insertion with a PostgreSQL transaction advisory lock, retaining existing quotas and cooldown rules.
- Add concurrent PostgreSQL tests for per-user admission and global capacity.

## 0.4.22 - 2026-09-06

- Keep retained Agent dead letters from blocking new command claims.
- Persist successful failure notifications separately from report metadata and retry unavailable notifications.
- Accept repeated failure notifications for the same failed request and agent, preserving terminal results.
- Test recovery across Agent restarts while retaining failed report data.

## 0.4.21 - 2026-09-06

- Reconcile processing console requests automatically in bounded batches, independent of browser polling.
- Isolate transient result-store failures per request and serialize detail updates with reconciliation.
- Cover local completion, AWS completion recovery, terminal failures, and batch traversal with regression tests.

## 0.4.20 - 2026-09-06

- Revoke existing console sessions after an administrator disables an account or rotates its password.
- Revoke other browser sessions after a password change while retaining the current session.
- Add PostgreSQL integration coverage for multi-session revocation and administrator session isolation.

## 0.4.19 - 2026-09-05

- Improved public typography, correlation-label readability, mobile navigation and tablet architecture layout.
- Balanced hero spacing and recovery cards, corrected footer mark alignment and enlarged login inputs.

## 0.4.18 - 2026-09-01

- Increased mobile architecture and failure-engineering step indices to a readable 14 px with stronger contrast.
- Extended responsive browser coverage to enforce the minimum rendered index size.

## 0.4.17 - 2026-09-01

- Restored the VulnFlow brand and private-console entry point in the public mobile header.
- Reworked the six-stage architecture flow into a readable vertical sequence on small screens instead of relying on a native horizontal scrollbar.
- Added responsive browser coverage for mobile navigation and the complete processing flow.

## 0.4.16 - 2026-08-30

- Show the sanitized request, scan, correlation, and event-chain identifiers in the public fixture manifest before replay starts.
- Hardened the RBAC integration assertion around the paginated scan-history response.

## 0.4.15 - 2026-08-30

- Propagated the persisted correlation identifier into the authenticated scan detail evidence panel.

## 0.4.14 - 2026-08-30

- Added the sanitized request, scan, event, and correlation identifiers to the public replay inspector.
- Marked fixture identifiers explicitly as synthetic and non-production telemetry.

## 0.4.13 - 2026-08-30

- Added latest scan status and completion context to the asset catalog.
- Made asset-to-scan navigation use the server-side asset filter instead of a decorative URL parameter.

## 0.4.12 - 2026-08-30

- Added server-side scan history filters for status and approved target.
- Restricted operator scan history to the operator's own requests while preserving admin visibility.
- Added an authorized result-summary endpoint backed by local findings or DynamoDB, with real finding counts, severities, scanner metadata, and processing duration in the detail view.
- Made severity bars scale to the actual result instead of assuming a fixed finding count.

## 0.4.11 - 2026-08-30

- Added real findings pagination to keep scan-scoped exploration usable for large reports.
- Exposed read-only main queue and DLQ telemetry in Operations, including degraded and unavailable states.
- Added explicit error states to administrative users, targets, and audit views.
- Removed the unused legacy public landing implementation to keep the public/private boundary unambiguous.

## 0.4.10 - 2026-08-30

- Reworked the public scan replay into an evidence explorer with a stable sanitized fixture manifest, deterministic event IDs, stage timings, technical event details, and a terminal-only findings summary.
- Removed the misleading pre-completed result state so the public page distinguishes fixture evidence from private production telemetry.

## 0.4.9 - 2026-08-29

- Added a separate immutable React console image with a static, sanitized public case study and a private operational surface for assets, scans, findings, runtime health, users, targets, and audit events.
- Added JDBC sessions, CSRF, BCrypt 12 passwords, `ADMIN`/`OPERATOR` authorization, temporary-password first access, login throttling, and an additive PostgreSQL UI control-plane migration.
- Added allowlisted on-demand scan requests with quotas, Agent health and capacity gates, leased claims, fencing tokens, heartbeat recovery, and backward-compatible Trivy uploads.
- Added Agent-side target identity validation so an enabled control-plane target
  cannot execute unless it is also present in the Agent allowlist.
- Improved safe command-scan failure diagnostics with a non-sensitive cause type.
- Added read-only SQS/DLQ telemetry permission, safe publication retry, production web routing and security headers, three-image release manifests, and web/backend/Agent health gates.
- Reduced uploaded Agent outbox retention to 24 hours while preserving pending and dead-letter reports, and kept all UI and scan execution flags disabled by default.
- Made the immutable deployer compatible with the pre-UI three-line release manifest during the first-console migration, while keeping new release validation strict.
- Minified the Roles Anywhere session policy and removed optional statement IDs while retaining the exact least-privilege actions and resources, keeping temporary sessions within AWS packed-policy limits.
- Authenticated private GHCR pulls during deployment with the workflow's short-lived read-only package token instead of requiring a persistent registry PAT.
- Persisted the refreshed security principal after a mandatory password change so the existing session can access the console without a spurious HTTP 428 response.

## 0.4.8 - 2026-08-02

- Enforced the real `arn:aws:iam::160172542031:mfa/movil` device in the exact-user
  Terraform operator trust and documented the temporary `vulnflow-admin` role
  session boundary.
- Activated encrypted, versioned S3 remote state with native lockfiles and
  tightened the state/application operator policies to the provider metadata,
  and Lambda event-source tagging actions demonstrated by reviewed applies;
  one-time verification and service-linked-role permissions were removed after
  use.
- Applied and verified the VulnFlow-only S3, SQS/DLQ, DynamoDB, Lambda,
  CloudWatch, IAM, and IAM Roles Anywhere resources in `eu-west-1`, without
  destroy actions or changes to unrelated infrastructure.
- Activated `prod,aws` on the VPS with short-lived Roles Anywhere credentials,
  disabled the local worker, retained PostgreSQL and all local volumes, and
  proved the agent-to-public-API path, duplicate handling, bounded retries,
  DLQ redrive, recovery, health checks, and local-mode rollback.

## 0.4.7 - 2026-08-01

- Replaced the unexecuted IAM Identity Center design with a single-account,
  exact-user `VulnFlowTerraformOperator` AssumeRole flow that preserves the AWS
  Free Plan and keeps Organizations disabled.
- Added an isolated, plan-only identity bootstrap for one operator role, two
  scoped policies, and their attachments, with optional real-MFA enforcement
  and no credential or access-key management.
- Hardened the Terraform identity preflight to accept only the exact STS role
  session and expanded CI, tests, runbooks, and policy documentation for the
  identity, state, application, and future Roles Anywhere boundaries.

## 0.4.6 - 2026-08-01

- Prepared an opt-in IAM Roles Anywhere identity with a trust-anchor-bound,
  certificate-CN-bound backend role and a duplicate least-privilege session
  policy; it remains disabled in the default application plan.
- Added digest-pinned Java container bases, the checksum-pinned AWS signing
  helper, temporary-session health gate,
  explicit AWS Compose override, and safe VPS runtime preparation flow without
  storing access keys.
- Completed both remote-state backend examples and added an Identity Center
  preflight that rejects persistent IAM-user credentials before Terraform work.

## 0.4.5 - 2026-08-01

- Added an isolated Terraform bootstrap for the private, encrypted, versioned
  S3 state bucket with public-access blocking, TLS enforcement, and destruction
  guards.
- Prepared the inactive application S3 backend configuration with native
  lockfiles and documented the two-phase state migration, scoped human
  permissions, Identity Center access, and future Roles Anywhere boundary.

## 0.4.4 - 2026-08-01

- Replaced the Lambda reserved-concurrency default with an SQS event-source
  maximum concurrency of two, keeping the demo bounded while allowing plans
  to work in AWS accounts whose regional concurrency quota is below 100.

## 0.4.3 - 2026-08-01

- Return the controlled API error envelope with HTTP 404 for missing static
  resources, including disabled OpenAPI endpoints, instead of treating them as
  unexpected HTTP 500 failures.

## 0.4.2 - 2026-08-01

- Routed Trivy OCI download temporary files to the durable agent volume so the
  production scan is not constrained by the container's 64 MiB `/tmp` tmpfs.
- Corrected the VPS bootstrap permissions for the non-secret targets file so
  the non-root containerized agent can read its bind-mounted configuration.

## 0.4.1 - 2026-08-01

- Added a production AWS SDK DynamoDB result store with event-identity fencing, deterministic finding batches, hidden partial writes, atomic commit markers, failed-result persistence, and paginated queries.
- Added the AWS-profile S3 upload and PostgreSQL publication outbox path, including `SKIP LOCKED` claims, stale-claim recovery, bounded backoff, claim-token fencing, and SQS publication outside database transactions.
- Added AWS result endpoints backed by DynamoDB while preserving the unchanged filesystem/PostgreSQL worker path under local and VPS profiles.
- Hardened the Lambda batch handler with finalized-event short-circuiting, permanent/transient classification, safe failed-result storage, and per-record retry responses.
- Added on-demand encrypted DynamoDB Terraform, table-scoped Lambda IAM, optional DLQ depth alarm, explicit `result_store_provider=dynamodb` deployment gate, and updated offline runbooks and ADRs.
- Added mocked DynamoDB coverage and a PostgreSQL-backed, fully simulated HTTP-to-Lambda-to-query demo with no AWS endpoint access.

## 0.4.0 - 2026-07-31

- Extracted the infrastructure-neutral report processor and versioned V1 ingestion event into a shared Maven module used by both the local worker and the SQS Lambda handler.
- Added explicit `ReportStorage`, `ProcessingResultStore`, and `IngestionMessagePublisher` ports plus disabled-by-default, mock-tested S3 and SQS AWS SDK adapters.
- Added a separately packaged Java Lambda batch handler with per-record failures and result-store idempotency boundaries, without local polling, SQL claim locks, application backoff, or manual dead-letter routing.
- Added conservative Terraform modules for private encrypted S3, SQS/DLQ, Lambda, least-privilege IAM, bounded CloudWatch retention, and the SQS event source mapping, with a fail-closed result-store readiness gate.
- Expanded CI to verify all Java modules, contracts, PostgreSQL integration tests, container artifacts, and Terraform formatting/validation without AWS credentials or AWS deployment.
- Added AWS coupling assessment, event contract, architecture/cost/runbook guidance, result-storage analysis, and ADRs for the shared core and runtime adapter boundaries.

## 0.3.1 - 2026-07-31

- Added a gated GitHub Actions CI/CD flow that verifies backend and agent,
  requires non-skipped PostgreSQL integration tests, publishes immutable GHCR
  images by commit SHA, and deploys only from `main`.
- Added a runtime-only production Compose bundle for private PostgreSQL,
  loopback-only backend, and a non-root containerized agent without a Docker
  socket, while preserving explicitly named data volumes.
- Added strict pinned-host SSH verification, commit-pinned actions, minimum
  workflow permissions, protected production concurrency, VPS-only runtime
  secrets, and an explicit deployment enable switch.
- Added health-gated deployment with bounded diagnostics and automatic rollback
  to the previous image manifest without promising Flyway database rollback.
- Added VPS bootstrap, Nginx/TLS, exact-SHA release, emergency recovery, agent,
  migration, secret, and deployment-pause documentation plus ADR-013.
- Enforced Linux line endings for shell entry points and normalized the agent
  Maven wrapper during image builds so Windows worktrees remain reproducible.

## 0.3.0 - 2026-07-31

- Added an independent Java 17 Linux agent that scans explicit container-image
  targets with Trivy and supports daemon, `--once`, `--check`, and `--status`
  operation.
- Added a durable bounded filesystem outbox with atomic writes, restart
  recovery, SHA-256 verification, persisted backoff, dead letter handling, and
  uploaded-only retention.
- Added safe shell-free Trivy execution with configurable path and timeout,
  bounded process output and report size, JSON validation, global concurrency,
  and per-target overlap protection.
- Added idempotent `PUT /api/v1/assets/resolve`, Flyway V5 external-identity
  uniqueness, duplicate-data upgrade policy, and real PostgreSQL concurrency
  coverage.
- Added a JDK HTTP multipart client with explicit `2xx`, authentication, asset
  re-resolution, functional `4xx`, `5xx`, timeout, DNS, and network policies.
- Added non-root systemd and Docker deployment options without mounting the
  Docker socket, plus deterministic fake-Trivy and optional real-Trivy demos.
- Updated CI to verify and build both backend and agent while keeping backend
  PostgreSQL integration tests mandatory.

## 0.2.0 - 2026-07-31

- Replaced synchronous Trivy processing with a persistent PostgreSQL ingestion
  queue and a configurable local background worker.
- Added secure local report storage with internally generated keys, temporary
  writes, atomic moves, traversal protection, and Docker volume persistence.
- Added bounded retries, deterministic backoff, dead-letter handling, explicit
  redrive, stale-job recovery, and attempt-aware completion guards.
- Added paginated ingestion-job APIs, Micrometer metrics, and PostgreSQL
  concurrency coverage for `SKIP LOCKED` and claim release.
- Added Flyway V3 constraints and indexes without modifying existing migrations.
- Added Flyway V4 with non-reusable UUID claim tokens, state-coherence checks,
  safe invalidation of existing processing claims, and an explicit 0.1.1 legacy
  scan policy.
- Added SHA-256 payload verification before parsing and conservative failure
  classification for deterministic, unknown, storage, and database errors.
- Added real flush rollback, ABA redrive, concurrent recovery, payload tamper,
  configuration validation, and V2-to-V4 Testcontainers coverage.
- Made PostgreSQL integration tests mandatory in the primary CI workflow.

## 0.1.1 - 2026-07-29

- Added explicit independent transactions for scan registration, completion,
  and failure recording.
- Added safe retries for failed scans, deterministic handling for concurrent
  uploads, and idempotent recovery of stale processing scans.
- Hardened Trivy structure validation, request error mapping, upload metadata,
  description limits, and stable pagination.
- Added stateless API-key authentication for `/api/v1/**` and localhost-only
  Docker port bindings.
- Added Flyway V2 for scan failure metadata and the processing-timeout index.
- Refreshed the Terraform AWS provider lock to an available version so
  non-deploying initialization and validation remain reproducible.
- Expanded unit and PostgreSQL integration coverage for retry, concurrency,
  rollback, security, client errors, and recovery.

## 0.1.0 - 2026-07-29

- Added the local-first Spring Boot API for assets, Trivy scans, findings, and
  dashboard summaries.
- Added PostgreSQL persistence, Flyway migrations, Docker Compose, tests,
  sample reports, and a repeatable demo.
- Fixed the Maven wrapper executable permission required by Linux CI runners.
- Added a non-deploying Terraform skeleton and architecture, security, and AWS
  roadmap documentation.

## [0.4.10] - 2026-08-29

- Prepared the repository for public release with a license, security policy,
  contribution guidance, and an explicit exclusion for generated analysis
  artifacts.
- Removed internal analysis work products from the release surface; historical
  references will be scrubbed before visibility changes.
