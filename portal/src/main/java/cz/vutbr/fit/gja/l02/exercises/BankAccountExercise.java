package cz.vutbr.fit.gja.l02.exercises;

/**
 * <b>L02-X01 - Exercise: write and pass JUnit 5 tests</b>
 *
 * <p><b>Slides:</b> GJA 2 (Testing, Maven and JAX), slides 5-10.</p>
 *
 * <p><b>Task:</b> complete the three TODOs so that the class follows the rules of
 * {@link BankAccount}, then write the missing test method (step 4) in
 * {@code BankAccountExerciseTest}. {@code AbstractBankAccountTest} is the model: it shows
 * {@code @BeforeEach}, {@code assertEquals} and {@code assertThrows}.</p>
 *
 * <p><b>Check your solution:</b> remove {@code @Disabled} from {@code BankAccountExerciseTest}
 * and run {@code mvn -pl portal test}.</p>
 *
 * <p><b>Sample solution:</b> {@code exercises.solution.BankAccountSolution}.
 * Try first, look later!</p>
 */
public class BankAccountExercise implements BankAccount {

    private long balance;

    @Override
    public long balance() {
        return balance;
    }

    @Override
    public void deposit(long amount) {
        // TODO (L02-X01, step 1): reject an amount that is zero or negative and add it to the balance otherwise.
        // Hint: the contract names the exception to throw; the test uses assertThrows to check it.
    }

    @Override
    public void withdraw(long amount) {
        // TODO (L02-X01, step 2): reject an amount that is zero or negative, as in deposit().
        // Hint: check the amount BEFORE you touch the balance.

        // TODO (L02-X01, step 3): reject an amount greater than the balance and subtract it otherwise.
        // Hint: it is a different exception from step 2, and a rejected withdrawal must not change the balance.
    }
}
