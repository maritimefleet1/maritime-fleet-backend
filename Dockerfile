# --- Stage 1: Build the Application ---
# Use Maven with Java 21 to build the app
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copy pom.xml and download dependencies first (caching layer)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code and build the jar (skipping tests for speed)
COPY src ./src
RUN mvn clean package -DskipTests

# --- Stage 2: Run the Application ---
# Use a lightweight Java 21 JRE for the final running container
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Copy the built jar from Stage 1
COPY --from=build /app/target/*.jar app.jar

# Expose port 8080 (Standard for Spring Boot)
EXPOSE 8080

# Command to start the app
ENTRYPOINT ["java", "-jar", "app.jar"]