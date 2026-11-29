package cz.vutbr.fit.gja.l01.exercises;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;

/**
 * Runs the L01-X01 tests against YOUR version of the exercise.
 *
 * <p>STUDENT: remove the {@code @Disabled} line below, then run {@code mvn -pl portal test}.</p>
 */
@Disabled("Remove this line when you have completed exercise L01-X01")
@DisplayName("L01-X01 your solution")
class AuthFilterExerciseTest extends AbstractAuthFilterTest {

    @Override
    protected AuthFilter create() {
        return new AuthFilterExercise();
    }
}
