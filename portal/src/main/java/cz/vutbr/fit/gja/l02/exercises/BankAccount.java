package cz.vutbr.fit.gja.l02.exercises;

/**
 * Contract shared by the exercise and its solution (L02-X01).
 *
 * <p>The rules below are what the tests check. Money is an amount in whole cents, so no
 * floating-point rounding is involved.</p>
 *
 * <ul>
 *   <li>a new account has balance {@code 0};</li>
 *   <li>{@link #deposit(long)} adds the amount; an amount that is zero or negative throws
 *       {@link IllegalArgumentException};</li>
 *   <li>{@link #withdraw(long)} subtracts the amount; an amount that is zero or negative throws
 *       {@link IllegalArgumentException};</li>
 *   <li>withdrawing more than the balance throws {@link IllegalStateException} and leaves the balance
 *       unchanged.</li>
 * </ul>
 */
public interface BankAccount {

    /** @return the current balance in cents */
    long balance();

    /**
     * Adds money to the account.
     *
     * @param amount cents to add, must be positive
     * @throws IllegalArgumentException if the amount is not positive
     */
    void deposit(long amount);

    /**
     * Takes money from the account.
     *
     * @param amount cents to take, must be positive and not greater than the balance
     * @throws IllegalArgumentException if the amount is not positive
     * @throws IllegalStateException    if the amount is greater than the balance
     */
    void withdraw(long amount);
}
