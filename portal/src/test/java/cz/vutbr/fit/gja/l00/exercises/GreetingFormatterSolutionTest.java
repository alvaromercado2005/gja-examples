package cz.vutbr.fit.gja.l00.exercises;

import cz.vutbr.fit.gja.l00.exercises.solution.GreetingFormatterSolution;
import org.junit.jupiter.api.DisplayName;

/** Runs the L00-X01 tests against the sample solution. Always enabled: the build checks the solution. */
@DisplayName("L00-X01 sample solution")
class GreetingFormatterSolutionTest extends AbstractGreetingFormatterTest {

    @Override
    protected GreetingFormatter create() {
        return new GreetingFormatterSolution();
    }
}
