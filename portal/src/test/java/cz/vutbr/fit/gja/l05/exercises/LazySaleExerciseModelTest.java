package cz.vutbr.fit.gja.l05.exercises;

import cz.vutbr.fit.gja.l06.model.Sale;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.primefaces.model.LazyDataModel;

/**
 * Runs the L05-X01 JUnit 5 tests against YOUR exercise class.
 *
 * <p>STUDENT: remove the {@code @Disabled} line below after completing the two TODOs
 * in {@link LazySaleExerciseModel}, then run {@code mvn -pl portal test}.</p>
 */
@Disabled("Remove this line when you have completed exercise L05-X01")
@DisplayName("L05-X01 your solution")
class LazySaleExerciseModelTest extends AbstractLazySaleModelTest {

    @Override
    protected LazyDataModel<Sale> createModel(LazySaleGateway gateway) {
        return new LazySaleExerciseModel(gateway);
    }
}