package cz.vutbr.fit.gja.person3;

import cz.vutbr.fit.gja.l02.exercises.solution.RestResourceSolution;
import cz.vutbr.fit.gja.l03.exercises.solution.AsyncConsumerSolution;
import cz.vutbr.fit.gja.l06.exercises.solution.CustomerSaleSolution;
import cz.vutbr.fit.gja.l06.exercises.solution.HqlSolution;
import cz.vutbr.fit.gja.l06.exercises.solution.StateSolution;
import org.junit.jupiter.api.Test;

class Person3SolutionTest {
    @Test void relation() throws Exception {
        ExerciseChecks.relation(CustomerSaleSolution.Customer.class, CustomerSaleSolution.Sale.class);
    }
    @Test void hql() {
        ExerciseChecks.hql(HqlSolution.customersByPrefix(), HqlSolution.saleCountByCustomer(),
                HqlSolution.expensiveSales());
    }
    @Test void states() { ExerciseChecks.states(StateSolution.predictions()); }
    @Test void async() { ExerciseChecks.async(AsyncConsumerSolution::new); }
    @Test void rest() throws Exception {
        RestResourceSolution solution = new RestResourceSolution();
        ExerciseChecks.rest(RestResourceSolution.class, solution::create, solution::get);
    }
}
