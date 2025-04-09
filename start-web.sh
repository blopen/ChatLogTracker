#!/bin/bash

# Prüfen, ob das JAR existiert und Java installiert ist
if [ -f target/logger-1.0-SNAPSHOT.jar ]; then
    echo "Starting ChatGPT Logger Web Application..."
    java -jar target/logger-1.0-SNAPSHOT.jar
else
    echo "Building the application first..."
    mvn clean package -DskipTests
    
    if [ $? -eq 0 ] && [ -f target/logger-1.0-SNAPSHOT.jar ]; then
        echo "Build successful. Starting application..."
        java -jar target/logger-1.0-SNAPSHOT.jar
    else
        echo "Failed to build the application. Please check the logs for errors."
        exit 1
    fi
fi