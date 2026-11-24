package cz.vutbr.fit.gja.l04.exercises;

import cz.vutbr.fit.gja.l04.exercises.solution.OrderTransactionSolution;
import org.junit.jupiter.api.DisplayName;

/**
 * Verifies that the sample solution {@link OrderTransactionSolution} passes all L04-X01 tests.
 */
@DisplayName("L04-X01 sample solution")
class OrderTransactionSolutionTest extends AbstractOrderTransactionTest {

    @Override
    protected Class<? extends OrderTransactionService> serviceClass() {
        return OrderTransactionSolution.class;
    }
}