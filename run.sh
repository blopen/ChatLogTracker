#!/bin/bash

# Create necessary directories
mkdir -p target/classes

# Compile all Java files
javac -d target/classes src/main/java/com/chatgpt/logger/**/*.java

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "Compilation successful. Running application..."
    # Run the application
    java -cp target/classes com.chatgpt.logger.Main
else
    echo "Compilation failed."
fi