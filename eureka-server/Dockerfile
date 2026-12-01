
# Use Java 17 runtime
FROM eclipse-temurin:17-jre

# Set working directory inside container
WORKDIR /app

# Copy Spring Boot JAR into container
COPY target/eureka-server-0.0.1-SNAPSHOT.jar app.jar

# Application port
EXPOSE 8761

# Start Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
