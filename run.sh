#!/bin/bash

echo "=========================================="
echo "  Java Fundamentals Koans"
echo "=========================================="
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "Error: Maven is not installed!"
    echo "Please install Maven from: https://maven.apache.org/download.cgi"
    exit 1
fi

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed!"
    echo "Please install Java 11 or higher from: https://adoptium.net/"
    exit 1
fi

echo "Running tests..."
echo ""

# Run Maven test
mvn test

echo ""
echo "=========================================="
echo "Tip: Edit src/test/java/JavaFundamentalsKoans.java"
echo "Replace __ with correct values to make tests pass"
echo "=========================================="
