package librarySystem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * LateFeeCalculatorTest - JUnit 5 test cases for LateFeeCalculator
 * Version 2: Tests for different book types (regular and premium)
 */
public class LateFeeCalculatorTest {

    private LateFeeCalculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new LateFeeCalculator();
    }

    // ===== Updated tests from V1 =====

    /**
     * Test case: Regular book returned on time (0 days late)
     * Expected: Fee should be $0
     */
    @Test
    public void testReturnedOnTime() {
        double expected = 0.0;
        double actual = calculator.calculateFee(0, "regular");
        assertEquals(expected, actual, 0.01, "Fee should be $0 when book is returned on time");
    }

    /**
     * Test case: Regular book returned 5 days late
     * Expected: Fee should be $10 (5 days * $2/day)
     */
    @Test
    public void testReturnedFiveDaysLate() {
        double expected = 10.0;
        double actual = calculator.calculateFee(5, "regular");
        assertEquals(expected, actual, 0.01, "Fee should be $10 for regular book 5 days late");
    }

    /**
     * Test case: Invalid input (negative days)
     * Expected: Fee should be $0
     */
    @Test
    public void testInvalidNegativeDays() {
        double expected = 0.0;
        double actual = calculator.calculateFee(-3, "regular");
        assertEquals(expected, actual, 0.01, "Fee should be $0 for invalid negative input");
    }

    // ===== New tests for V2 =====

    /**
     * Test case: Premium book returned 3 days late
     * Expected: Fee should be $15 (3 days * $5/day)
     */
    @Test
    public void testPremiumBookThreeDaysLate() {
        double expected = 15.0;
        double actual = calculator.calculateFee(3, "premium");
        assertEquals(expected, actual, 0.01, "Fee should be $15 for premium book 3 days late");
    }

    /**
     * Test case: Invalid book type (e.g., "gold"), 4 days late
     * Expected: Fee should be $8 (treated as regular: 4 days * $2/day)
     */
    @Test
    public void testInvalidBookTypeFourDaysLate() {
        double expected = 8.0;
        double actual = calculator.calculateFee(4, "gold");
        assertEquals(expected, actual, 0.01, "Fee should be $8 for invalid book type (treated as regular)");
    }
}
