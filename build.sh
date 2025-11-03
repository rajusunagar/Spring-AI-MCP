#!/bin/bash

echo "Building Spring AI Plugin Hub..."

# Build orchestrator
echo "Building orchestrator..."
mvn clean package -DskipTests

# Build weather plugin
echo "Building weather plugin..."
cd plugins/weather-plugin
mvn clean package -DskipTests
cd ../..

# Build finance plugin
echo "Building finance plugin..."
cd plugins/finance-plugin
mvn clean package -DskipTests
cd ../..

echo "Build completed!"