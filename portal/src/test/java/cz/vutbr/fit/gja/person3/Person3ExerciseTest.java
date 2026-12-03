package cz.vutbr.fit.gja.person3;

import cz.vutbr.fit.gja.l02.exercises.RestResourceExercise;
import cz.vutbr.fit.gja.l03.exercises.AsyncConsumerExercise;
import cz.vutbr.fit.gja.l06.exercises.CustomerSaleExercise;
import cz.vutbr.fit.gja.l06.exercises.HqlExercise;
import cz.vutbr.fit.gja.l06.exercises.StateExercise;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/** Remove @Disabled after filling the TODOs; these are the same checks as the sample solution. */
@Disabled("Complete the TODOs of the exercises first")
class Person3ExerciseTest {
    @Test void relation() throws Exception {
        ExerciseChecks.relation(CustomerSaleExercise.Customer.class, CustomerSaleExercise.Sale.class);
    }
    @Test void hql() {
        ExerciseChecks.hql(HqlExercise.customersByPrefix(), HqlExercise.saleCountByCustomer(),
                HqlExercise.expensiveSales());
    }
    @Test void states() { ExerciseChecks.states(StateExercise.predictions()); }
    @Test void async() { ExerciseChecks.async(AsyncConsumerExercise::new); }
    @Test void rest() throws Exception {
        RestResourceExercise exercise = new RestResourceExercise();
        ExerciseChecks.rest(RestResourceExercise.class, exercise::create, exercise::get);
    }
}
