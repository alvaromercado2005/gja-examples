package cz.vutbr.fit.gja.l04.exercises;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;

/**
 * Runs the L04-X02 JUnit 5 tests against YOUR exercise class.
 *
 * <p>STUDENT: remove the {@code @Disabled} line below after completing the three TODOs
 * in {@link JsfLifecycleExercise}, then run the tests.</p>
 */
@Disabled("Remove this line when you have completed exercise L04-X02")
@DisplayName("L04-X02 your solution")
class JsfLifecycleExerciseTest extends AbstractJsfLifecycleTest {

    @Override
    protected JsfLifecycleQuiz createQuiz() {
        return new JsfLifecycleExercise();
    }
}