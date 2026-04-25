# GUI Calculator Application with JUnit Testing

## Project Overview
This project implements a modern GUI Calculator application in Java with comprehensive JUnit unit testing. It demonstrates software engineering best practices including separation of concerns, unit testing, and user interface design.

## Project Structure
```
├── Calculator.java         # Core calculation logic
├── CalculatorGUI.java      # Swing-based GUI interface
├── CalculatorTest.java     # JUnit test suite (30+ tests)
├── run.sh                  # Linux/Mac build & run script
├── run.bat                 # Windows build & run script
├── Lab_Report_Experiment_3.1.docx  # Complete lab report
└── README.md               # This file
```

## Features

### Calculator Features
- **Basic Operations**: Addition, Subtraction, Multiplication, Division
- **Advanced Operations**: Percentage, Square Root, Power
- **Modern GUI**: Dark-themed interface inspired by iOS calculator
- **Error Handling**: Graceful handling of divide-by-zero and invalid operations
- **Responsive Design**: Hover effects and smooth interactions

### Testing Features
- **30+ Test Cases** covering:
  - Positive and negative number operations
  - Decimal number calculations
  - Edge cases (zero operations, boundary conditions)
  - Exception testing (divide-by-zero, negative square root)
  - Assertion method demonstrations
- **Complete Test Coverage** of all calculator methods
- **Automated Test Execution** with detailed output

## Requirements

### Software
- Java Development Kit (JDK) 8 or higher
- JUnit 4.13.2 (auto-downloaded by scripts)
- Hamcrest Core 1.3 (auto-downloaded by scripts)

### Hardware
- Computer with minimum 4 GB RAM
- Any operating system (Windows, Linux, macOS)

## Quick Start

### For Linux/Mac:
```bash
chmod +x run.sh
./run.sh
```

### For Windows:
```cmd
run.bat
```

The script will:
1. Download JUnit dependencies if needed
2. Compile all Java files
3. Run the complete JUnit test suite
4. Launch the GUI Calculator

## Manual Compilation & Execution

### Step 1: Download JUnit Libraries
Download these files to a `lib/` directory:
- [junit-4.13.2.jar](https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar)
- [hamcrest-core-1.3.jar](https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar)

### Step 2: Compile
```bash
# Create bin directory
mkdir bin

# Compile Calculator classes
javac -d bin Calculator.java CalculatorGUI.java

# Compile Test class (Linux/Mac)
javac -cp .:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar:bin -d bin CalculatorTest.java

# Compile Test class (Windows)
javac -cp .;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar;bin -d bin CalculatorTest.java
```

### Step 3: Run Tests
```bash
# Linux/Mac
java -cp bin:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar org.junit.runner.JUnitCore CalculatorTest

# Windows
java -cp bin;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar org.junit.runner.JUnitCore CalculatorTest
```

### Step 4: Run GUI
```bash
java -cp bin CalculatorGUI
```

## Test Coverage

The test suite includes:

### Addition Tests (5 tests)
- Positive numbers
- Negative numbers
- Mixed sign numbers
- Decimal numbers
- Addition with zero

### Subtraction Tests (4 tests)
- Positive numbers
- Negative numbers
- Results in negative
- Decimal numbers

### Multiplication Tests (5 tests)
- Positive numbers
- Negative numbers
- Mixed sign numbers
- Multiplication by zero
- Decimal numbers

### Division Tests (5 tests)
- Positive numbers
- Negative numbers
- Mixed sign numbers
- Decimal numbers
- Division by zero (exception test)

### Advanced Operations (11 tests)
- Percentage calculations
- Square root (positive, zero, decimal, negative exception)
- Power calculations (positive, zero exponent, negative exponent, decimal)

### Assertion Tests (3 tests)
- assertTrue demonstration
- assertFalse demonstration
- assertNotNull demonstration

## GUI Calculator Usage

### Basic Operations
1. Click number buttons to enter values
2. Click operation buttons (+, −, ×, ÷)
3. Click = to see result

### Special Functions
- **AC**: Clear all (All Clear)
- **±**: Toggle positive/negative sign
- **%**: Convert to percentage
- **√**: Calculate square root
- **.**: Add decimal point

### Color Coding
- **Light Gray**: Function buttons (AC, ±, %)
- **Orange**: Operator buttons (+, −, ×, ÷, =, √)
- **Dark Gray**: Number buttons (0-9, .)

## Understanding the Code

### Calculator.java
Contains pure business logic with no GUI dependencies:
```java
public double add(double a, double b) {
    return a + b;
}
```

### CalculatorGUI.java
Implements the user interface using Java Swing:
- JFrame for main window
- JTextField for display
- JButton for input
- Event listeners for user interaction

### CalculatorTest.java
JUnit test class with annotations:
```java
@Before      // Runs before each test
@After       // Runs after each test
@Test        // Marks a test method
@Test(expected = Exception.class)  // Tests exception throwing
```

## Lab Report

The complete lab report (`Lab_Report_Experiment_3.1.docx`) includes:
- Detailed theory and background
- Algorithm and procedure
- Test case documentation
- Results and analysis
- Viva questions with answers

## Common Issues & Solutions

### Issue: JUnit not found
**Solution**: Ensure JUnit JARs are in the `lib/` directory and included in classpath

### Issue: GUI doesn't appear
**Solution**: Verify Java installation and DISPLAY settings (for Linux)

### Issue: Tests fail unexpectedly
**Solution**: Check if Calculator.java compiled correctly. Ensure decimal precision tolerance (0.001) in assertEquals

### Issue: Class not found error
**Solution**: Verify all classes are compiled to the `bin/` directory

## Course Information

**Subject**: Software Engineering (23CSH-374)  
**Department**: B.E. Computer Science and Engineering  
**Semester**: 6th  
**Experiment**: 3.1 - Unit Testing with JUnit

## Author Notes

This implementation demonstrates:
- Clean separation of concerns (Model-View pattern)
- Comprehensive unit testing practices
- Modern GUI design principles
- Error handling and edge case management
- Professional documentation

## License
Educational project for Software Engineering course.
