#!/bin/bash

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "Maven is not installed. Installing Maven..."
    # This is a simplified approach; in a real environment you might want a more comprehensive installation
    if command -v apt-get &> /dev/null; then
        apt-get update && apt-get install -y maven
    else
        echo "Could not install Maven. Please install it manually."
        exit 1
    fi
fi

echo "Building the application with Maven..."
mvn clean package -DskipTests

# Check if the build was successful
if [ $? -eq 0 ]; then
    echo "Build successful. Running application..."
    # Run the Spring Boot application
    java -jar target/logger-1.0-SNAPSHOT.jar
else
    echo "Build failed."
fi