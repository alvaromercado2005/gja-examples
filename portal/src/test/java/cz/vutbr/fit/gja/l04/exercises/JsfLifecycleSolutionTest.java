package cz.vutbr.fit.gja.l04.exercises;

import cz.vutbr.fit.gja.l04.exercises.solution.JsfLifecycleSolution;
import org.junit.jupiter.api.DisplayName;

/**
 * Verifies that the sample solution {@link JsfLifecycleSolution} passes all L04-X02 tests.
 */
@DisplayName("L04-X02 sample solution")
class JsfLifecycleSolutionTest extends AbstractJsfLifecycleTest {

    @Override
    protected JsfLifecycleQuiz createQuiz() {
        return new JsfLifecycleSolution();
    }
}