package cz.vutbr.fit.gja.l01.exercises;

import cz.vutbr.fit.gja.l01.exercises.solution.AuthFilterSolution;
import org.junit.jupiter.api.DisplayName;

/** Runs the L01-X01 tests against the sample solution. Always enabled: the build checks the solution. */
@DisplayName("L01-X01 sample solution")
class AuthFilterSolutionTest extends AbstractAuthFilterTest {

    @Override
    protected AuthFilter create() {
        return new AuthFilterSolution();
    }
}
