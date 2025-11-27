#!/bin/bash

# Build script for JSON Formatter

echo "Building JSON Formatter..."

# Create target directory if it doesn't exist
mkdir -p target/classes

# Compile main source files
echo "Compiling main source files..."
javac -d target/classes src/main/java/*.java

if [ $? -eq 0 ]; then
    echo "Main classes compiled successfully!"
else
    echo "Error compiling main classes!"
    exit 1
fi

# Compile test files
echo "Compiling test files..."
javac -cp target/classes -d target/classes src/test/java/JsonFormatterTest.java

if [ $? -eq 0 ]; then
    echo "Test classes compiled successfully!"
else
    echo "Error compiling test classes!"
    exit 1
fi

echo "Build completed successfully!"
echo ""
echo "To run the tests, execute: java -cp target/classes JsonFormatterTest"
echo "To run the main formatter demo, execute: java -cp target/classes JsonFormatter"