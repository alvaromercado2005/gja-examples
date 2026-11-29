package cz.vutbr.fit.gja.l02.exercises;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;

/**
 * Runs the L02-X01 tests against YOUR version of the exercise.
 *
 * <p>STUDENT: remove the {@code @Disabled} line below, complete step 4, then run
 * {@code mvn -pl portal test}.</p>
 */
@Disabled("Remove this line when you have completed exercise L02-X01")
@DisplayName("L02-X01 your solution")
class BankAccountExerciseTest extends AbstractBankAccountTest {

    @Override
    protected BankAccount create() {
        return new BankAccountExercise();
    }

    // TODO (L02-X01, step 4): write this test yourself. Deposit 100, withdraw 500 inside assertThrows
    // (IllegalStateException), and then check with assertEquals that the balance is still 100.
    // Hint: copy the structure of withdrawMoreThanBalanceFails() in AbstractBankAccountTest and add the
    // final assertion. Delete the fail(...) line when the test is written.
    @Test
    @DisplayName("Step 4: a rejected withdrawal leaves the balance unchanged")
    void rejectedWithdrawalKeepsBalance() {
        fail("Not written yet: complete step 4");
    }
}
