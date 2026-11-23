package cz.vutbr.fit.gja.l04.transactions;

import jakarta.ejb.TransactionAttributeType;

/**
 * Immutable view model representing one row in the EJB transaction propagation table.
 */
public class TxMatrixRow {

    private final TransactionAttributeType attribute;
    private final String specRule;
    private String withoutTxResult = "Not run yet";
    private boolean withoutTxError;
    private String withTxResult = "Not run yet";
    private boolean withTxError;

    public TxMatrixRow(TransactionAttributeType attribute, String specRule) {
        this.attribute = attribute;
        this.specRule = specRule;
    }

    public TransactionAttributeType getAttribute() {
        return attribute;
    }

    public String getSpecRule() {
        return specRule;
    }

    public String getWithoutTxResult() {
        return withoutTxResult;
    }

    public void setWithoutTxResult(String withoutTxResult, boolean error) {
        this.withoutTxResult = withoutTxResult;
        this.withoutTxError = error;
    }

    public boolean isWithoutTxError() {
        return withoutTxError;
    }

    public String getWithTxResult() {
        return withTxResult;
    }

    public void setWithTxResult(String withTxResult, boolean error) {
        this.withTxResult = withTxResult;
        this.withTxError = error;
    }

    public boolean isWithTxError() {
        return withTxError;
    }
}