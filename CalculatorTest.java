import org.junit.*;
import static org.junit.Assert.*;

/**
 * JUnit Test Class for Calculator
 * Tests all calculator operations with various test cases
 */
public class CalculatorTest {
    
    private Calculator calculator;
    
    /**
     * Setup method - runs before each test
     */
    @Before
    public void setUp() {
        calculator = new Calculator();
        System.out.println("Setting up test...");
    }
    
    /**
     * Teardown method - runs after each test
     */
    @After
    public void tearDown() {
        calculator = null;
        System.out.println("Test completed.\n");
    }
    
    /**
     * Runs once before all tests
     */
    @BeforeClass
    public static void beforeClass() {
        System.out.println("========================================");
        System.out.println("  CALCULATOR JUNIT TESTING");
        System.out.println("========================================\n");
    }
    
    /**
     * Runs once after all tests
     */
    @AfterClass
    public static void afterClass() {
        System.out.println("========================================");
        System.out.println("  ALL TESTS COMPLETED");
        System.out.println("========================================");
    }
    
    // ==================== ADDITION TESTS ====================
    
    @Test
    public void testAddPositiveNumbers() {
        System.out.println("Test: Add positive numbers (10 + 20)");
        double result = calculator.add(10, 20);
        assertEquals(30.0, result, 0.001);
    }
    
    @Test
    public void testAddNegativeNumbers() {
        System.out.println("Test: Add negative numbers (-10 + -20)");
        double result = calculator.add(-10, -20);
        assertEquals(-30.0, result, 0.001);
    }
    
    @Test
    public void testAddMixedNumbers() {
        System.out.println("Test: Add mixed numbers (10 + -5)");
        double result = calculator.add(10, -5);
        assertEquals(5.0, result, 0.001);
    }
    
    @Test
    public void testAddDecimalNumbers() {
        System.out.println("Test: Add decimal numbers (10.5 + 20.7)");
        double result = calculator.add(10.5, 20.7);
        assertEquals(31.2, result, 0.001);
    }
    
    @Test
    public void testAddZero() {
        System.out.println("Test: Add with zero (10 + 0)");
        double result = calculator.add(10, 0);
        assertEquals(10.0, result, 0.001);
    }
    
    // ==================== SUBTRACTION TESTS ====================
    
    @Test
    public void testSubtractPositiveNumbers() {
        System.out.println("Test: Subtract positive numbers (30 - 10)");
        double result = calculator.subtract(30, 10);
        assertEquals(20.0, result, 0.001);
    }
    
    @Test
    public void testSubtractNegativeNumbers() {
        System.out.println("Test: Subtract negative numbers (-10 - -20)");
        double result = calculator.subtract(-10, -20);
        assertEquals(10.0, result, 0.001);
    }
    
    @Test
    public void testSubtractResultNegative() {
        System.out.println("Test: Subtract resulting in negative (10 - 20)");
        double result = calculator.subtract(10, 20);
        assertEquals(-10.0, result, 0.001);
    }
    
    @Test
    public void testSubtractDecimalNumbers() {
        System.out.println("Test: Subtract decimal numbers (25.5 - 10.3)");
        double result = calculator.subtract(25.5, 10.3);
        assertEquals(15.2, result, 0.001);
    }
    
    // ==================== MULTIPLICATION TESTS ====================
    
    @Test
    public void testMultiplyPositiveNumbers() {
        System.out.println("Test: Multiply positive numbers (5 × 6)");
        double result = calculator.multiply(5, 6);
        assertEquals(30.0, result, 0.001);
    }
    
    @Test
    public void testMultiplyNegativeNumbers() {
        System.out.println("Test: Multiply negative numbers (-5 × -6)");
        double result = calculator.multiply(-5, -6);
        assertEquals(30.0, result, 0.001);
    }
    
    @Test
    public void testMultiplyMixedNumbers() {
        System.out.println("Test: Multiply mixed numbers (5 × -6)");
        double result = calculator.multiply(5, -6);
        assertEquals(-30.0, result, 0.001);
    }
    
    @Test
    public void testMultiplyByZero() {
        System.out.println("Test: Multiply by zero (5 × 0)");
        double result = calculator.multiply(5, 0);
        assertEquals(0.0, result, 0.001);
    }
    
    @Test
    public void testMultiplyDecimalNumbers() {
        System.out.println("Test: Multiply decimal numbers (2.5 × 4.0)");
        double result = calculator.multiply(2.5, 4.0);
        assertEquals(10.0, result, 0.001);
    }
    
    // ==================== DIVISION TESTS ====================
    
    @Test
    public void testDividePositiveNumbers() {
        System.out.println("Test: Divide positive numbers (20 ÷ 4)");
        double result = calculator.divide(20, 4);
        assertEquals(5.0, result, 0.001);
    }
    
    @Test
    public void testDivideNegativeNumbers() {
        System.out.println("Test: Divide negative numbers (-20 ÷ -4)");
        double result = calculator.divide(-20, -4);
        assertEquals(5.0, result, 0.001);
    }
    
    @Test
    public void testDivideMixedNumbers() {
        System.out.println("Test: Divide mixed numbers (20 ÷ -4)");
        double result = calculator.divide(20, -4);
        assertEquals(-5.0, result, 0.001);
    }
    
    @Test
    public void testDivideDecimalNumbers() {
        System.out.println("Test: Divide decimal numbers (10.5 ÷ 2.5)");
        double result = calculator.divide(10.5, 2.5);
        assertEquals(4.2, result, 0.001);
    }
    
    @Test(expected = ArithmeticException.class)
    public void testDivideByZero() {
        System.out.println("Test: Divide by zero (10 ÷ 0) - should throw exception");
        calculator.divide(10, 0);
    }
    
    // ==================== PERCENTAGE TESTS ====================
    
    @Test
    public void testPercentage() {
        System.out.println("Test: Calculate percentage (50% of 200)");
        double result = calculator.percentage(200, 50);
        assertEquals(100.0, result, 0.001);
    }
    
    @Test
    public void testPercentageDecimal() {
        System.out.println("Test: Calculate decimal percentage (12.5% of 80)");
        double result = calculator.percentage(80, 12.5);
        assertEquals(10.0, result, 0.001);
    }
    
    @Test
    public void testPercentageZero() {
        System.out.println("Test: Calculate zero percentage (0% of 100)");
        double result = calculator.percentage(100, 0);
        assertEquals(0.0, result, 0.001);
    }
    
    // ==================== SQUARE ROOT TESTS ====================
    
    @Test
    public void testSquareRootPositive() {
        System.out.println("Test: Square root of positive number (√25)");
        double result = calculator.sqrt(25);
        assertEquals(5.0, result, 0.001);
    }
    
    @Test
    public void testSquareRootZero() {
        System.out.println("Test: Square root of zero (√0)");
        double result = calculator.sqrt(0);
        assertEquals(0.0, result, 0.001);
    }
    
    @Test
    public void testSquareRootDecimal() {
        System.out.println("Test: Square root of decimal (√2.25)");
        double result = calculator.sqrt(2.25);
        assertEquals(1.5, result, 0.001);
    }
    
    @Test(expected = ArithmeticException.class)
    public void testSquareRootNegative() {
        System.out.println("Test: Square root of negative (√-25) - should throw exception");
        calculator.sqrt(-25);
    }
    
    // ==================== POWER TESTS ====================
    
    @Test
    public void testPowerPositive() {
        System.out.println("Test: Power of positive numbers (2³)");
        double result = calculator.power(2, 3);
        assertEquals(8.0, result, 0.001);
    }
    
    @Test
    public void testPowerZero() {
        System.out.println("Test: Power of zero (5⁰)");
        double result = calculator.power(5, 0);
        assertEquals(1.0, result, 0.001);
    }
    
    @Test
    public void testPowerNegativeExponent() {
        System.out.println("Test: Power with negative exponent (2⁻²)");
        double result = calculator.power(2, -2);
        assertEquals(0.25, result, 0.001);
    }
    
    @Test
    public void testPowerDecimal() {
        System.out.println("Test: Power with decimal (4^0.5 = √4)");
        double result = calculator.power(4, 0.5);
        assertEquals(2.0, result, 0.001);
    }
    
    // ==================== ASSERTION TESTS ====================
    
    @Test
    public void testAssertTrue() {
        System.out.println("Test: assertTrue - verify 10 + 5 equals 15");
        assertTrue("Sum should be 15", calculator.add(10, 5) == 15);
    }
    
    @Test
    public void testAssertFalse() {
        System.out.println("Test: assertFalse - verify 10 - 5 does not equal 10");
        assertFalse("Result should not be 10", calculator.subtract(10, 5) == 10);
    }
    
    @Test
    public void testAssertNotNull() {
        System.out.println("Test: assertNotNull - verify calculator object exists");
        assertNotNull("Calculator should not be null", calculator);
    }
}
