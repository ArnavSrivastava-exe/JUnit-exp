/**
 * Calculator class containing core calculation logic
 * This class will be tested using JUnit
 */
public class Calculator {
    
    /**
     * Adds two numbers
     * @param a First number
     * @param b Second number
     * @return Sum of a and b
     */
    public double add(double a, double b) {
        return a + b;
    }
    
    /**
     * Subtracts second number from first
     * @param a First number
     * @param b Second number
     * @return Difference of a and b
     */
    public double subtract(double a, double b) {
        return a - b;
    }
    
    /**
     * Multiplies two numbers
     * @param a First number
     * @param b Second number
     * @return Product of a and b
     */
    public double multiply(double a, double b) {
        return a * b;
    }
    
    /**
     * Divides first number by second
     * @param a First number (dividend)
     * @param b Second number (divisor)
     * @return Quotient of a and b
     * @throws ArithmeticException if b is zero
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
    
    /**
     * Calculates percentage
     * @param value The value
     * @param percentage The percentage
     * @return Percentage of the value
     */
    public double percentage(double value, double percentage) {
        return (value * percentage) / 100;
    }
    
    /**
     * Calculates square root
     * @param value The value
     * @return Square root of the value
     * @throws ArithmeticException if value is negative
     */
    public double sqrt(double value) {
        if (value < 0) {
            throw new ArithmeticException("Cannot calculate square root of negative number");
        }
        return Math.sqrt(value);
    }
    
    /**
     * Calculates power
     * @param base The base
     * @param exponent The exponent
     * @return base raised to the power of exponent
     */
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }
}
