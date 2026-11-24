package cz.vutbr.fit.gja.l04.exercises;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;

/**
 * Runs the L04-X01 JUnit 5 tests against YOUR exercise class.
 *
 * <p>STUDENT: remove the {@code @Disabled} line below after completing the four TODOs
 * in {@link OrderTransactionExercise}, then run the tests.</p>
 */
@Disabled("Remove this line when you have completed exercise L04-X01")
@DisplayName("L04-X01 your solution")
class OrderTransactionExerciseTest extends AbstractOrderTransactionTest {

    @Override
    protected Class<? extends OrderTransactionService> serviceClass() {
        return OrderTransactionExercise.class;
    }
}