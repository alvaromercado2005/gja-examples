package cz.vutbr.fit.gja.l04.exercises;

import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Shared JUnit 5 verification suite for exercise L04-X01.
 * Executed against both the sample solution (enabled) and the student exercise (once enabled).
 */
abstract class AbstractOrderTransactionTest {

    protected abstract Class<? extends OrderTransactionService> serviceClass();

    @Test
    @DisplayName("Step 1: placeOrder() uses REQUIRED")
    void placeOrderUsesRequired() throws NoSuchMethodException {
        assertAttribute("placeOrder", TransactionAttributeType.REQUIRED);
    }

    @Test
    @DisplayName("Step 2: writeAuditLog() uses REQUIRES_NEW")
    void writeAuditLogUsesRequiresNew() throws NoSuchMethodException {
        assertAttribute("writeAuditLog", TransactionAttributeType.REQUIRES_NEW);
    }

    @Test
    @DisplayName("Step 3: deductInventory() uses MANDATORY")
    void deductInventoryUsesMandatory() throws NoSuchMethodException {
        assertAttribute("deductInventory", TransactionAttributeType.MANDATORY);
    }

    @Test
    @DisplayName("Step 4: generateExternalReport() uses NEVER")
    void generateExternalReportUsesNever() throws NoSuchMethodException {
        assertAttribute("generateExternalReport", TransactionAttributeType.NEVER);
    }

    private void assertAttribute(String methodName, TransactionAttributeType expected)
            throws NoSuchMethodException {
        Method method = serviceClass().getDeclaredMethod(methodName);
        TransactionAttribute annotation = method.getAnnotation(TransactionAttribute.class);
        assertNotNull(annotation,
                "Method " + methodName + "() must declare @TransactionAttribute");
        assertEquals(expected, annotation.value(),
                "Wrong TransactionAttributeType on " + methodName + "()");
    }
}