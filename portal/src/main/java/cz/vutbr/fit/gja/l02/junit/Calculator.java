package cz.vutbr.fit.gja.l02.junit;

/**
 * <b>L02-E02 - JUnit 5: the class under test</b>
 *
 * <p><b>Demonstrates:</b> a small class with no dependencies - the ideal target of a unit test.
 * Its test, {@code src/test/java/.../l02/junit/CalculatorTest}, uses {@code @Test},
 * {@code @BeforeEach}/{@code @AfterEach} and {@code @ParameterizedTest}.</p>
 *
 * <p><b>Slides:</b> GJA 2 (Testing, Maven and CDI), slides 11-20.</p>
 *
 * <p><b>Try it:</b> run {@code mvn -pl portal test -Dtest=CalculatorTest} and read the report.</p>
 *
 * <p><b>Pitfall:</b> an untested branch (such as division by zero) is where bugs hide;
 * test the exception with {@code assertThrows}, not only the happy path.</p>
 */
public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        // PITFALL: without this check, a / b with ints throws ArithmeticException, but with
        // doubles it silently returns Infinity - decide the contract and test it.
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return (double) a / b;
    }
}