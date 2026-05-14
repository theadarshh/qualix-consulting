# ── Stage 1: Build ──────────────────────────────────────────────────────
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app
COPY backend/pom.xml .
COPY backend/src ./src
RUN apk add --no-cache maven && mvn clean package -DskipTests -q

# ── Stage 2: Runtime ────────────────────────────────────────────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Add non-root user for security
RUN addgroup -S qualix && adduser -S qualix -G qualix

COPY --from=build /app/target/qualix-consulting-3.0.0.jar app.jar

RUN chown qualix:qualix app.jar
USER qualix

EXPOSE 8080

ENTRYPOINT ["java", \
  "-Xmx450m", \
  "-XX:+UseSerialGC", \
  "-XX:MaxMetaspaceSize=128m", \
  "-Djava.security.egd=file:/dev/./urandom", \
  "-jar", "app.jar"]
