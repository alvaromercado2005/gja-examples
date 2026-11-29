package cz.vutbr.fit.gja.l02.exercises.solution;

import cz.vutbr.fit.gja.l02.exercises.BankAccount;

/**
 * <b>L02-X01 - Sample solution.</b>
 *
 * <p>Tested by {@code BankAccountSolutionTest} on every build, so the sample solution can never silently break.</p>
 */
public class BankAccountSolution implements BankAccount {

    private long balance;

    @Override
    public long balance() {
        return balance;
    }

    @Override
    public void deposit(long amount) {
        // Step 1: validate first, so a bad call never changes the state.
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + amount);
        }
        balance += amount;
    }

    @Override
    public void withdraw(long amount) {
        // Step 2: a wrong ARGUMENT (the caller's mistake) is an IllegalArgumentException...
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + amount);
        }
        // Step 3: ...but a valid amount that the STATE cannot afford is an IllegalStateException.
        // The check comes before the subtraction, so a rejected withdrawal leaves the balance unchanged.
        if (amount > balance) {
            throw new IllegalStateException("Insufficient funds: balance " + balance + ", requested " + amount);
        }
        balance -= amount;
    }
}
