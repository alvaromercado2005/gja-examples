package cz.vutbr.fit.gja.l02.exercises;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * The model tests of exercise L02-X01, written ONCE and run against both implementations.
 *
 * <p>Read them first: they show the three tools of slides 5-10. {@code @BeforeEach} builds the fixture
 * (a fresh account) before every test, {@code assertEquals} compares a result and {@code assertThrows}
 * checks that an exception is thrown. Your own test (step 4) goes in {@code BankAccountExerciseTest}.</p>
 */
abstract class AbstractBankAccountTest {

    protected BankAccount account;

    /** @return the implementation to test */
    protected abstract BankAccount create();

    // JUnit creates a new test object for every test method and runs this first, so each test starts
    // with an empty account and tests can never depend on each other.
    @BeforeEach
    void setUp() {
        account = create();
    }

    @Test
    @DisplayName("A new account is empty")
    void newAccountIsEmpty() {
        assertEquals(0, account.balance());
    }

    @Test
    @DisplayName("Step 1: deposit adds to the balance")
    void depositAdds() {
        account.deposit(500);
        account.deposit(250);
        assertEquals(750, account.balance());
    }

    @Test
    @DisplayName("Step 1: deposit rejects zero and negative amounts")
    void depositRejectsNonPositive() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-10));
    }

    @Test
    @DisplayName("Step 2: withdraw rejects zero and negative amounts")
    void withdrawRejectsNonPositive() {
        account.deposit(100);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-1));
    }

    @Test
    @DisplayName("Step 3: withdraw subtracts from the balance")
    void withdrawSubtracts() {
        account.deposit(500);
        account.withdraw(200);
        assertEquals(300, account.balance());
    }

    @Test
    @DisplayName("Step 3: withdrawing more than the balance fails")
    void withdrawMoreThanBalanceFails() {
        account.deposit(100);
        assertThrows(IllegalStateException.class, () -> account.withdraw(101));
    }
}
