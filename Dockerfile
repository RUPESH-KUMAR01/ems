# ── Stage 1: Build ──────────────────────────────────────────────────────────
FROM maven:3.9-eclipse-temurin-17-alpine AS builder

WORKDIR /app

# Cache dependencies before copying source
COPY pom.xml .
RUN mvn dependency:go-offline -q

COPY src/ src/
RUN mvn -q -DskipTests package

# ── Stage 2: Runtime ─────────────────────────────────────────────────────────
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY --from=builder /app/target/event-management-system-1.0-SNAPSHOT.jar app.jar
COPY config.yml config.yml

EXPOSE 8080 8081

CMD ["java", "-jar", "app.jar", "server", "config.yml"]
