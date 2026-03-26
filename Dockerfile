# Use official lightweight Java 17 runtime
FROM eclipse-temurin:17-jdk-alpine

# Set working directory inside container
WORKDIR /app

# Copy your JAR file into container
COPY target/notes-manager-1.0-SNAPSHOT.jar app.jar

# Create a folder for persistent data
RUN mkdir -p /app/data

# Set environment variable for data folder
ENV NOTES_DATA=/app/data

# Run the JAR
ENTRYPOINT ["java", "-jar", "app.jar"]
