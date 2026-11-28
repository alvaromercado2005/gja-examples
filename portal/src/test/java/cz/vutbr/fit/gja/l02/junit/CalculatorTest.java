package cz.vutbr.fit.gja.l02.junit;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * <b>L02-E02 - JUnit 5 Testing</b>
 *
 * <p><b>Demonstrates:</b> JUnit 5 annotations like @Test, fixtures (@BeforeEach),
 * and parameterized tests running during standard Maven builds.</p>
 * <p><b>Slides:</b> GJA 2 (Testing, Maven and CDI), slides 11-20.</p>
 * <p><b>Pitfall:</b> Tests must never depend on external database states or network
 * availability to ensure they pass reliably during {@code mvn package}.</p>
 */
public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        // Initializing test fixture before each test execution
        calculator = new Calculator();
    }

    @AfterEach
    void tearDown() {
        // Clean up resources if necessary after each test
        calculator = null;
    }

    @Test
    @DisplayName("Test basic addition operation")
    void testAdd() {
        int result = calculator.add(2, 3);
        // Using assertions to verify expected vs actual behavior
        assertEquals(5, result, "2 + 3 should equal 5");
    }

    @ParameterizedTest(name = "{0} + {1} should equal {2}")
    @CsvSource({
        "1, 1, 2",
        "2, 3, 5",
        "10, 20, 30"
    })
    void testParameterizedAdd(int a, int b, int expected) {
        // Parameterized tests allow running the same test logic with multiple data sets
        assertEquals(expected, calculator.add(a, b));
    }
}