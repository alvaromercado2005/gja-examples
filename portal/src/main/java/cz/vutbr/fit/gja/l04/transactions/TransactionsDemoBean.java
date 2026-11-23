package cz.vutbr.fit.gja.l04.transactions;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.ejb.TransactionAttributeType;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * <b>L04-E05 - EJB Transaction Propagation Matrix (demo backing bean)</b>
 *
 * <p>Drives the interactive matrix comparing all six {@link TransactionAttributeType}
 * values when invoked without an active transaction versus inside an existing one.</p>
 */
@Named("l04TransactionsDemoBean")
@ViewScoped
public class TransactionsDemoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private CallerTxBean callerBean;

    private List<TxMatrixRow> rows;
    private final List<String> traceLog = new ArrayList<>();

    @PostConstruct
    void init() {
        rows = List.of(
                new TxMatrixRow(TransactionAttributeType.REQUIRED,
                        "Uses active TX if present; otherwise starts a new TX (default)."),
                new TxMatrixRow(TransactionAttributeType.REQUIRES_NEW,
                        "Always starts a new TX; suspends any active TX until finished."),
                new TxMatrixRow(TransactionAttributeType.MANDATORY,
                        "Must run inside an active TX; throws EJBTransactionRequiredException if none."),
                new TxMatrixRow(TransactionAttributeType.SUPPORTS,
                        "Joins active TX if present; runs without TX otherwise."),
                new TxMatrixRow(TransactionAttributeType.NOT_SUPPORTED,
                        "Always runs without TX; suspends any active TX during the call."),
                new TxMatrixRow(TransactionAttributeType.NEVER,
                        "Must run without TX; throws EJBException if called inside an active TX.")
        );
    }

    /** Executes a single row without an active caller transaction. */
    public void testWithoutTx(TxMatrixRow row) {
        CallerTxBean.TxCallOutcome out = callerBean.invokeWithoutTx(row.getAttribute());
        row.setWithoutTxResult(out.cellLabel(), out.error());
        traceLog.add(out.logLine());
    }

    /** Executes a single row inside an active caller transaction (TX1). */
    public void testWithTx(TxMatrixRow row) {
        CallerTxBean.TxCallOutcome out = callerBean.invokeWithTx(row.getAttribute());
        row.setWithTxResult(out.cellLabel(), out.error());
        traceLog.add(out.logLine());
    }

    /** Executes all 12 combinations (6 attributes x 2 caller states) in order. */
    public void runAll() {
        traceLog.clear();
        for (TxMatrixRow row : rows) {
            testWithoutTx(row);
            testWithTx(row);
        }
    }

    public List<TxMatrixRow> getRows() {
        return rows;
    }

    public String getTraceLogText() {
        return String.join("\n", traceLog);
    }
}