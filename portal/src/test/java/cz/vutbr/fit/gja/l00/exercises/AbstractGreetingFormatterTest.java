package cz.vutbr.fit.gja.l00.exercises;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * The tests of exercise L00-X01, written ONCE and run against both implementations.
 *
 * <p>Pattern used by every exercise of the portal: an abstract test with a factory method,
 * one subclass for the sample solution (enabled) and one for the student's version
 * (disabled until the student removes {@code @Disabled}).</p>
 */
abstract class AbstractGreetingFormatterTest {

    private GreetingFormatter formatter;

    /** @return the implementation to test */
    protected abstract GreetingFormatter create();

    @BeforeEach
    void setUp() {
        formatter = create();
    }

    @ParameterizedTest(name = "missing name [{0}] -> stranger")
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    @DisplayName("Step 1: missing name")
    void missingName(String name) {
        assertEquals("Hello, stranger!", formatter.format(name));
    }

    @ParameterizedTest(name = "[{0}] -> [{1}]")
    @CsvSource(delimiter = '|', value = {
            "anna        | Hello, Anna!",
            "'  anna  '  | Hello, Anna!",
            "aNNA        | Hello, Anna!",
            "PETR        | Hello, Petr!",
            "x           | Hello, X!"
    })
    @DisplayName("Step 2 and 3: normalised name")
    void normalisedName(String name, String expected) {
        assertEquals(expected, formatter.format(name));
    }

    @Test
    @DisplayName("Result is never null")
    void neverNull() {
        assertEquals("Hello, Jan!", formatter.format("jan"));
    }
}
