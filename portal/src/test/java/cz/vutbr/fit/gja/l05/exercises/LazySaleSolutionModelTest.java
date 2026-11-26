package cz.vutbr.fit.gja.l05.exercises;

import cz.vutbr.fit.gja.l05.exercises.solution.LazySaleSolutionModel;
import cz.vutbr.fit.gja.l06.model.Sale;
import org.junit.jupiter.api.DisplayName;
import org.primefaces.model.LazyDataModel;

/**
 * Verifies that the sample solution {@link LazySaleSolutionModel} passes all L05-X01 tests.
 */
@DisplayName("L05-X01 sample solution")
class LazySaleSolutionModelTest extends AbstractLazySaleModelTest {

    @Override
    protected LazyDataModel<Sale> createModel(LazySaleGateway gateway) {
        return new LazySaleSolutionModel(gateway);
    }
}