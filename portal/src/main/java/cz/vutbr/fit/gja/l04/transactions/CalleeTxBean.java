package cz.vutbr.fit.gja.l04.transactions;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.transaction.Status;
import jakarta.transaction.TransactionSynchronizationRegistry;

/**
 * <b>L04-E05 - Container-Managed Transactions (callee EJB)</b>
 *
 * <p><b>Demonstrates:</b> how each {@link TransactionAttributeType} behaves when invoked
 * with or without an active JTA transaction. Uses {@link TransactionSynchronizationRegistry}
 * to inspect the live JTA transaction key inside the callee.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides 27-28.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; EJB Transactions, run any row (or all 12 combinations)
 * and compare the caller's transaction ID against the callee's transaction ID.</p>
 *
 * <p><b>Pitfall:</b> calling another method on {@code this} (self-invocation) bypasses the
 * EJB container proxy, so {@code @TransactionAttribute} annotations on the target method
 * are completely ignored.</p>
 *
 * @see CallerTxBean
 * @see jakarta.ejb.TransactionAttribute
 */
@Stateless
public class CalleeTxBean {

    @Resource
    private TransactionSynchronizationRegistry txRegistry;

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public String runRequired() {
        return describeCurrentTx("REQUIRED");
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public String runRequiresNew() {
        return describeCurrentTx("REQUIRES_NEW");
    }

    @TransactionAttribute(TransactionAttributeType.MANDATORY)
    public String runMandatory() {
        return describeCurrentTx("MANDATORY");
    }

    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    public String runSupports() {
        return describeCurrentTx("SUPPORTS");
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public String runNotSupported() {
        return describeCurrentTx("NOT_SUPPORTED");
    }

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public String runNever() {
        return describeCurrentTx("NEVER");
    }

    /** Formats whether a JTA transaction is active in the callee and its short identity hash. */
    public String currentTxId() {
        if (txRegistry.getTransactionStatus() == Status.STATUS_NO_TRANSACTION
                || txRegistry.getTransactionKey() == null) {
            return "NONE";
        }
        return "TX@" + Integer.toHexString(System.identityHashCode(txRegistry.getTransactionKey()));
    }

    private String describeCurrentTx(String attribute) {
        return attribute + " -> callee tx = " + currentTxId();
    }
}