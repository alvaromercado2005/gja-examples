package cz.vutbr.fit.gja.l04.exercises;

/**
 * <b>L04-X01 - Contract for the EJB Transaction Attributes Exercise</b>
 *
 * <p>Defines four business operations of an order-processing EJB. Each method
 * requires a specific {@code @TransactionAttribute(TransactionAttributeType....)}
 * annotation according to its transactional contract:</p>
 * <ul>
 *   <li>{@link #placeOrder()} — must join an active transaction or start a new one.</li>
 *   <li>{@link #writeAuditLog()} — must always execute in a brand-new independent
 *       transaction so audit records survive even if the outer order rolls back.</li>
 *   <li>{@link #deductInventory()} — must only be called inside an existing caller
 *       transaction (throwing {@code EJBTransactionRequiredException} otherwise).</li>
 *   <li>{@link #generateExternalReport()} — must never run inside an active transaction
 *       (throwing {@code EJBException} if a transaction is present).</li>
 * </ul>
 */
public interface OrderTransactionService {

    String placeOrder();

    String writeAuditLog();

    String deductInventory();

    String generateExternalReport();
}