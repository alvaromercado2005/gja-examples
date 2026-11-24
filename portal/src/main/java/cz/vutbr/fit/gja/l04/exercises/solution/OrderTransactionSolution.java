package cz.vutbr.fit.gja.l04.exercises.solution;

import cz.vutbr.fit.gja.l04.exercises.OrderTransactionService;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;

/**
 * <b>L04-X01 - Sample Solution: EJB Container-Managed Transaction Attributes</b>
 *
 * <p>Reference implementation for {@link OrderTransactionService} showing the four
 * required {@link TransactionAttributeType} annotations.</p>
 */
@Stateless
public class OrderTransactionSolution implements OrderTransactionService {

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public String placeOrder() {
        return "Order placed";
    }

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public String writeAuditLog() {
        return "Audit entry written";
    }

    @Override
    @TransactionAttribute(TransactionAttributeType.MANDATORY)
    public String deductInventory() {
        return "Inventory deducted";
    }

    @Override
    @TransactionAttribute(TransactionAttributeType.NEVER)
    public String generateExternalReport() {
        return "External report generated";
    }
}