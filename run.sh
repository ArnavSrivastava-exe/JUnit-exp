#!/bin/bash

echo "=========================================="
echo "  CALCULATOR PROJECT - BUILD & RUN"
echo "=========================================="
echo ""

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Create directories
mkdir -p bin
mkdir -p lib

# Step 1: Download JUnit if not present
echo -e "${BLUE}Step 1: Checking JUnit...${NC}"
if [ ! -f "lib/junit-4.13.2.jar" ] || [ ! -f "lib/hamcrest-core-1.3.jar" ]; then
    echo "Downloading JUnit 4.13.2..."
    curl -L -o lib/junit-4.13.2.jar https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar
    curl -L -o lib/hamcrest-core-1.3.jar https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar
    echo -e "${GREEN}JUnit downloaded successfully!${NC}"
else
    echo -e "${GREEN}JUnit already present.${NC}"
fi
echo ""

# Step 2: Compile Calculator and GUI
echo -e "${BLUE}Step 2: Compiling Calculator classes...${NC}"
javac -d bin Calculator.java CalculatorGUI.java
if [ $? -eq 0 ]; then
    echo -e "${GREEN}Calculator compiled successfully!${NC}"
else
    echo -e "${RED}Compilation failed!${NC}"
    exit 1
fi
echo ""

# Step 3: Compile Test class
echo -e "${BLUE}Step 3: Compiling Test class...${NC}"
javac -cp .:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar:bin -d bin CalculatorTest.java
if [ $? -eq 0 ]; then
    echo -e "${GREEN}Tests compiled successfully!${NC}"
else
    echo -e "${RED}Test compilation failed!${NC}"
    exit 1
fi
echo ""

# Step 4: Run JUnit Tests
echo -e "${BLUE}Step 4: Running JUnit Tests...${NC}"
echo "=========================================="
java -cp bin:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar org.junit.runner.JUnitCore CalculatorTest
echo "=========================================="
echo ""

# Step 5: Launch GUI
echo -e "${BLUE}Step 5: Launching Calculator GUI...${NC}"
echo "Press Ctrl+C to stop the GUI"
echo ""
java -cp bin CalculatorGUI
