# --- Build stage ---
FROM gradle:9-jdk21 AS build
WORKDIR /app
COPY --chown=gradle:gradle . .

RUN gradle test --tests "com.accenture.test.franchise.Application.Services.*" --no-daemon
RUN gradle bootJar --no-daemon

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

RUN addgroup -S appgroup && adduser -S appuser -G appgroup

COPY --from=build /app/build/libs/*.jar app.jar

USER appuser

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
