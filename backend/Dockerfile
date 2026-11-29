FROM eclipse-temurin:17-jdk-alpine@sha256:c4ca466f9ff25bdb4d28ff87199655c027d37b00226469e61d53f5fa11aae873 AS build

WORKDIR /workspace
COPY backend/.mvn/ backend/.mvn/
COPY backend/mvnw backend/mvnw
COPY pom.xml ./
COPY processing-core/pom.xml processing-core/pom.xml
COPY aws/aws-adapters/pom.xml aws/aws-adapters/pom.xml
COPY aws/lambda-processor/pom.xml aws/lambda-processor/pom.xml
COPY backend/pom.xml backend/pom.xml
COPY agent/pom.xml agent/pom.xml
RUN chmod +x backend/mvnw && backend/mvnw -B -ntp -f pom.xml -pl backend -am dependency:go-offline
COPY processing-core/src/ processing-core/src/
COPY aws/aws-adapters/src/ aws/aws-adapters/src/
COPY aws/lambda-processor/src/ aws/lambda-processor/src/
COPY backend/src/ backend/src/
RUN backend/mvnw -B -ntp -f pom.xml -pl backend -am -Dmaven.test.skip=true package

FROM eclipse-temurin:17-jre-alpine@sha256:2b4113ae80e31f103b284dd3bc3e008add670cf8555417b5b289fa1128f2f0a3

ARG AWS_SIGNING_HELPER_VERSION=1.8.6
ARG AWS_SIGNING_HELPER_SHA256=3553fdc515e5682541a9ebdd37031ec7f461169aa13ccbb6fbd5b7259644113d

RUN apk add --no-cache ca-certificates gcompat libstdc++ \
    && wget -q \
      "https://rolesanywhere.amazonaws.com/releases/${AWS_SIGNING_HELPER_VERSION}/X86_64/Linux/Amzn2023/aws_signing_helper" \
      -O /tmp/aws_signing_helper \
    && echo "${AWS_SIGNING_HELPER_SHA256}  /tmp/aws_signing_helper" | sha256sum -c - \
    && install -m 0755 /tmp/aws_signing_helper /usr/local/bin/aws_signing_helper \
    && rm -f /tmp/aws_signing_helper \
    && addgroup -S vulnflow \
    && adduser -S vulnflow -G vulnflow \
    && mkdir -p /var/lib/vulnflow/reports \
    && chown -R vulnflow:vulnflow /var/lib/vulnflow
WORKDIR /app
COPY --from=build /workspace/backend/target/vulnflow-backend-*.jar app.jar
USER vulnflow

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
