# --- Build stage: compiles the Spring Boot app with Maven ---
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests -B

# --- Run stage: small runtime image, just the built jar ---
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/mylife-portfolio-0.0.1-SNAPSHOT.jar app.jar

# Render (and most hosts) provide the port to listen on via $PORT;
# application.properties already reads this (server.port=${PORT:8080}).
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
