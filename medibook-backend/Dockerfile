# Use official OpenJDK image as base
FROM eclipse-temurin:17-jdk-jammy

# Set working directory inside the container
WORKDIR /app

# Copy the packaged jar file (replace with your jar name)
COPY target/medibook-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your Spring Boot app listens on
EXPOSE 9092

# Run the jar file
ENTRYPOINT ["java","-jar","app.jar"]
