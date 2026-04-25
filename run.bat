@echo off
echo ==========================================
echo   CALCULATOR PROJECT - BUILD ^& RUN
echo ==========================================
echo.

REM Create directories
if not exist "bin" mkdir bin
if not exist "lib" mkdir lib

REM Step 1: Download JUnit if not present
echo Step 1: Checking JUnit...
if not exist "lib\junit-4.13.2.jar" (
    echo Downloading JUnit 4.13.2...
    curl -L -o lib\junit-4.13.2.jar https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar
    curl -L -o lib\hamcrest-core-1.3.jar https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar
    echo JUnit downloaded successfully!
) else (
    echo JUnit already present.
)
echo.

REM Step 2: Compile Calculator and GUI
echo Step 2: Compiling Calculator classes...
javac -d bin Calculator.java CalculatorGUI.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo Calculator compiled successfully!
echo.

REM Step 3: Compile Test class
echo Step 3: Compiling Test class...
javac -cp .;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar;bin -d bin CalculatorTest.java
if %errorlevel% neq 0 (
    echo Test compilation failed!
    pause
    exit /b 1
)
echo Tests compiled successfully!
echo.

REM Step 4: Run JUnit Tests
echo Step 4: Running JUnit Tests...
echo ==========================================
java -cp bin;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar org.junit.runner.JUnitCore CalculatorTest
echo ==========================================
echo.

REM Step 5: Launch GUI
echo Step 5: Launching Calculator GUI...
echo Press Ctrl+C to stop the GUI
echo.
java -cp bin CalculatorGUI
