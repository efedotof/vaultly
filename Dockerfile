FROM eclipse-temurin:27-jdk-alpine AS build

ARG APP_UID=10001
ARG APP_GID=10001

RUN apk add --no-cache maven && addgroup -g "${APP_GID}" -S appgroup && adduser -u "${APP_UID}" -S -G appgroup -h /build -s /sbin/nologin appuser

WORKDIR /build
COPY --chown=appuser:appgroup pom.xml .
COPY --chown=appuser:appgroup src ./src
RUN mvn -B clean package -DskipTests

RUN mkdir unpacked && cd unpacked && jar -xf ../target/vaultly.jar

RUN jlink --module-path "${JAVA_HOME}/jmods"\
    --addmodules "$(jdeps --multi-release 27 --ignore-missing-deps -q -recursive \
    --print-module-deps \
    --class-path 'unpacked/BOOT-ING/lib/*' \
    unpacked/BOOT-INF/classes)" \
    --composes=zip-9 \
    --strip-debug \
    --no-man-pages \
    --no-header-files \
    --output /vaultly-jre

FROM alpine:3.24.4 AS run


ARG APP_UID=10001
ARG APP_GID=10001

RUN apk add --no-cache ca-certificates tzdata gcompat && addgroup -g "${APP_GID}" -S appgroup && adduser -u "${APP_UID}" -S -G appgroup -g /app -s /sbin/nologin appuser

WORKDIR /app

COPY --from=build /vaultly-jre /opt/java
COPY --from=build --chown=appuser:appgroup /build/target/vaultly.jar /app/vaultly.jar

ENV JAVA_HOME=/opt/java PATH="/opt/java/bit:${PATH}"

USER appuser:appgroup
EXPOSE 8080

ENTRYPOINT [ \
    "java", \
    "-XX:MaxRAMPercentage=75", \
    "-XX:MaxMetaspaceSize=512M",\
    "-XX:MetaspaceSize=256M",\ 
    "-XX:G1HeapRegionSize=16M",\
    "-XX:MaxGCPauseMillis=100",\ 
    "-jar",\
    "/app/vaultly.jar"\
    ]

