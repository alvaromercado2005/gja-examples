package cz.vutbr.fit.gja.l00.exercises;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;

/**
 * Runs the L00-X01 tests against YOUR version of the exercise.
 *
 * <p>STUDENT: remove the {@code @Disabled} line below, then run {@code mvn -pl portal test}.</p>
 */
@Disabled("Remove this line when you have completed exercise L00-X01")
@DisplayName("L00-X01 your solution")
class GreetingFormatterExerciseTest extends AbstractGreetingFormatterTest {

    @Override
    protected GreetingFormatter create() {
        return new GreetingFormatterExercise();
    }
}
