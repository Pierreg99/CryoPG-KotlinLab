FROM gradle:8.9-jdk17 AS build
WORKDIR /app
COPY --chown=gradle:gradle . .
RUN ./gradlew -PlockDependencies=true :backend:installDist --no-daemon
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/engineering/backend/build/install/backend/ /app/
USER 10001:10001
EXPOSE 8080
ENV PORT=8080
ENTRYPOINT ["/app/bin/backend"]
