# ==========================================
# STAGE 1: BUILD
# ==========================================
FROM eclipse-temurin:17-jdk-jammy AS builder
WORKDIR /app

# Copy gradle wrapper and settings to leverage cache
COPY gradlew .
COPY gradle gradle
COPY build.gradle settings.gradle ./
COPY domain/build.gradle domain/
COPY application/build.gradle application/
COPY infrastructure/build.gradle infrastructure/
COPY presentation/build.gradle presentation/

# Give execution rights
RUN chmod +x ./gradlew

# Download dependencies (cachable step)
RUN ./gradlew dependencies --no-daemon || true

# Copy source code
COPY . .

# Build the presentation module
RUN ./gradlew :presentation:bootJar --no-daemon

# ==========================================
# STAGE 2: RUN
# ==========================================
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app

EXPOSE 8080

# Copy the built jar from the builder stage
COPY --from=builder /app/presentation/build/libs/*-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
