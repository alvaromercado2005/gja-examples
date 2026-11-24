package cz.vutbr.fit.gja.l04.exercises;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;

/**
 * <b>L04-X01 - Exercise: EJB Container-Managed Transaction Attributes</b>
 *
 * <p><b>Task:</b> add the appropriate {@link TransactionAttribute} annotation to each
 * of the four business methods below so they satisfy the rules documented in
 * {@link OrderTransactionService}.</p>
 *
 * <p><b>Check your solution:</b> open {@code OrderTransactionExerciseTest} (in
 * {@code src/test/java}), remove its {@code @Disabled} annotation, and run the JUnit 5
 * test suite. When all tests pass, your annotations are right.</p>
 *
 * <p><b>Sample solution:</b> {@code exercises.solution.OrderTransactionSolution}.
 * Try first, look later!</p>
 *
 * @see OrderTransactionService
 * @see jakarta.ejb.TransactionAttribute
 * @see jakarta.ejb.TransactionAttributeType
 */
@Stateless
public class OrderTransactionExercise implements OrderTransactionService {

    // TODO (L04-X01, step 1): annotate placeOrder() so it uses an active transaction if one
    // exists, or starts a new transaction otherwise (the standard default behavior).
    // Hint: check TransactionAttributeType values on slide 27.
    @Override
    public String placeOrder() {
        return "Order placed";
    }

    // TODO (L04-X01, step 2): annotate writeAuditLog() so it ALWAYS starts a new transaction,
    // suspending any active caller transaction until the audit entry commits.
    // Hint: which attribute isolates a nested operation from an outer rollback?
    @Override
    public String writeAuditLog() {
        return "Audit entry written";
    }

    // TODO (L04-X01, step 3): annotate deductInventory() so it requires an already-active
    // caller transaction and throws EJBTransactionRequiredException if called without one.
    // Hint: this attribute forbids starting a new transaction when none is active.
    @Override
    public String deductInventory() {
        return "Inventory deducted";
    }

    // TODO (L04-X01, step 4): annotate generateExternalReport() so it is forbidden from running
    // inside any active transaction (throwing EJBException if the caller has one).
    // Hint: opposite of MANDATORY — rejects any active transaction.
    @Override
    public String generateExternalReport() {
        return "External report generated";
    }
}