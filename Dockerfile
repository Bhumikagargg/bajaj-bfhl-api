# Stage 1: Build the application
FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app

# Copy the pom.xml and source code
COPY pom.xml .
COPY src ./src

# Build the package
RUN mvn clean package -DskipTests

# Stage 2: Create the runtime image
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copy the built jar from the build stage
COPY --from=build /app/target/bfhl-0.0.1-SNAPSHOT.jar bfhl-app.jar

# Expose port 8080 (Railway / Render default or customizable)
EXPOSE 8080

# Run the jar file
ENTRYPOINT ["java", "-jar", "bfhl-app.jar"]
