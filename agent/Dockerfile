FROM eclipse-temurin:17-jdk-jammy@sha256:96ac8197b2cbc2bb0f9fbcbf91dbb0015f43b3c76a1cb351892da12e7bb91bed AS build
WORKDIR /workspace
COPY .mvn .mvn
COPY mvnw pom.xml ./
RUN sed -i 's/\r$//' mvnw \
    && chmod +x mvnw \
    && ./mvnw --batch-mode --no-transfer-progress dependency:go-offline
COPY src src
RUN ./mvnw --batch-mode --no-transfer-progress -DskipTests package

FROM aquasec/trivy:0.76.2@sha256:8f6bb947dbc528902e11f2f5be52f7b519f6a39d5d148f41166f2040499768fb AS trivy

FROM eclipse-temurin:17-jre-jammy@sha256:c6a5dd70fb24f4e07ef88cbda8efb613a5a649a1af071a41de8eaabd1ee6b5da
ARG AGENT_UID=10001
ARG AGENT_GID=10001
RUN groupadd --gid ${AGENT_GID} vulnflow-agent \
    && useradd --uid ${AGENT_UID} --gid ${AGENT_GID} --no-create-home --shell /usr/sbin/nologin vulnflow-agent \
    && mkdir -p /var/lib/vulnflow-agent/tmp /etc/vulnflow-agent \
    && chown -R vulnflow-agent:vulnflow-agent /var/lib/vulnflow-agent
COPY --from=trivy /usr/local/bin/trivy /usr/local/bin/trivy
COPY --from=build /workspace/target/vulnflow-agent-*.jar /opt/vulnflow-agent/vulnflow-agent.jar
USER vulnflow-agent:vulnflow-agent
VOLUME ["/var/lib/vulnflow-agent"]
ENTRYPOINT ["java", "-jar", "/opt/vulnflow-agent/vulnflow-agent.jar"]
