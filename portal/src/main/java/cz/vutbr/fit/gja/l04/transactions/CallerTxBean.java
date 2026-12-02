package cz.vutbr.fit.gja.l04.transactions;

import jakarta.annotation.Resource;
import jakarta.ejb.EJB;
import jakarta.ejb.EJBException;
import jakarta.ejb.EJBTransactionRequiredException;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.transaction.Status;
import jakarta.transaction.TransactionSynchronizationRegistry;

/**
 * <b>L04-E05 - Container-Managed Transactions (caller EJB)</b>
 *
 * <p>Acts as the outer EJB ({@code Bean-1} in slide 28) that invokes {@link CalleeTxBean}
 * either inside an active container transaction ({@code REQUIRED}) or outside any
 * transaction ({@code NOT_SUPPORTED}), catching container transaction exceptions so the
 * web UI can display them cleanly.</p>
 *
 * @see CalleeTxBean
 */
@Stateless
public class CallerTxBean {

    @EJB
    private CalleeTxBean callee;

    @Resource
    private TransactionSynchronizationRegistry txRegistry;

    /**
     * Entry point WITH an active caller transaction (TX1).
     */
    // PITFALL: REQUIRED is the default @TransactionAttribute on all EJB business methods
    // under Container-Managed Transaction (CMT) demarcation.
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public TxCallOutcome invokeWithTx(TransactionAttributeType targetAttribute) {
        String callerTx = callerTxId();
        return dispatch(callerTx, targetAttribute);
    }

    /**
     * Entry point WITHOUT an active caller transaction (NONE).
     */
    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public TxCallOutcome invokeWithoutTx(TransactionAttributeType targetAttribute) {
        String callerTx = callerTxId();
        return dispatch(callerTx, targetAttribute);
    }

    private TxCallOutcome dispatch(String callerTx, TransactionAttributeType attr) {
        try {
            String raw = switch (attr) {
                case REQUIRED -> callee.runRequired();
                case REQUIRES_NEW -> callee.runRequiresNew();
                case MANDATORY -> callee.runMandatory();
                case SUPPORTS -> callee.runSupports();
                case NOT_SUPPORTED -> callee.runNotSupported();
                case NEVER -> callee.runNever();
            };
            String calleeTx = raw.substring(raw.indexOf("callee tx = ") + "callee tx = ".length());
            String summary = formatOutcome(callerTx, calleeTx);
            String trace = "[Caller " + callerTx + "] -> @TransactionAttribute(" + attr + ") -> " + summary;
            return new TxCallOutcome(summary, trace, false);

        } catch (EJBTransactionRequiredException ex) {
            String summary = "EJBTransactionRequiredException (active TX required)";
            String trace = "[Caller " + callerTx + "] -> @TransactionAttribute(" + attr + ") -> THREW " + summary;
            return new TxCallOutcome(summary, trace, true);

        } catch (EJBException ex) {
            // PITFALL: Calling a NEVER method with an active TX throws EJBException (a container
            // system exception, not an application exception), so the container marks the caller's
            // TX1 for rollback (setRollbackOnly) automatically even though we catch it here.
            String summary = "EJBException (TX forbidden for NEVER)";
            String trace = "[Caller " + callerTx + "] -> @TransactionAttribute(" + attr + ") -> THREW " + summary;
            return new TxCallOutcome(summary, trace, true);
        }
    }

    private String formatOutcome(String callerTx, String calleeTx) {
        if ("NONE".equals(callerTx) && "NONE".equals(calleeTx)) {
            return "No TX (runs non-transactional)";
        }
        if ("NONE".equals(callerTx)) {
            return "Started new " + calleeTx;
        }
        if ("NONE".equals(calleeTx)) {
            return "Suspended " + callerTx + " -> No TX";
        }
        if (callerTx.equals(calleeTx)) {
            return "Joined same " + calleeTx;
        }
        return "Suspended " + callerTx + " -> New " + calleeTx;
    }

    private String callerTxId() {
        if (txRegistry.getTransactionStatus() == Status.STATUS_NO_TRANSACTION
                || txRegistry.getTransactionKey() == null) {
            return "NONE";
        }
        return "TX@" + Integer.toHexString(System.identityHashCode(txRegistry.getTransactionKey()));
    }

    /** Result of a single caller -> callee transactional invocation. */
    public record TxCallOutcome(String cellLabel, String logLine, boolean error) {
    }
}