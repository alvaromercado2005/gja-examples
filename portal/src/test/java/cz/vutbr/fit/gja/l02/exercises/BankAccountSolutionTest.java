package cz.vutbr.fit.gja.l02.exercises;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import cz.vutbr.fit.gja.l02.exercises.solution.BankAccountSolution;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Runs the L02-X01 tests against the sample solution. Always enabled: the build checks the solution.
 * It also holds the sample answer of step 4.
 */
@DisplayName("L02-X01 sample solution")
class BankAccountSolutionTest extends AbstractBankAccountTest {

    @Override
    protected BankAccount create() {
        return new BankAccountSolution();
    }

    // Sample answer of step 4: the test has two parts. assertThrows proves the call is rejected and
    // assertEquals proves the rejection did not damage the balance.
    @Test
    @DisplayName("Step 4: a rejected withdrawal leaves the balance unchanged")
    void rejectedWithdrawalKeepsBalance() {
        account.deposit(100);

        assertThrows(IllegalStateException.class, () -> account.withdraw(500));

        assertEquals(100, account.balance());
    }
}
