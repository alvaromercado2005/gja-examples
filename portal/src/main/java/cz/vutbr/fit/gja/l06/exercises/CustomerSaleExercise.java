package cz.vutbr.fit.gja.l06.exercises;

import java.util.ArrayList;
import java.util.List;

/**
 * <b>L06-X01 - Exercise: bidirectional relationship</b>
 * <p><b>Task:</b> complete the two sides of a bidirectional Customer–Sale mapping.</p>
 * <p><b>Check your solution:</b> remove @Disabled from
 * {@code src/test/java/cz/vutbr/fit/gja/person3/Person3ExerciseTest} and run mvn -pl portal test.</p>
 * <p><b>Sample solution:</b> exercises.solution.CustomerSaleSolution</p>
 */
public final class CustomerSaleExercise {
    private CustomerSaleExercise() { }

    public static class Customer {
        // TODO (L06-X01, step 1): map the inverse side; Sale.customer owns the FK.
        // Hint: use mappedBy with the name of the field on Sale.
        private List<Sale> sales = new ArrayList<>();
        public List<Sale> getSales() { return sales; }
        public void addSale(Sale sale) {
            sales.add(sale);
            sale.setCustomer(this);
        }
    }

    public static class Sale {
        // TODO (L06-X01, step 2): map the owning side and name its FK column.
        // Hint: the FK belongs to the sale table.
        private Customer customer;
        public Customer getCustomer() { return customer; }
        public void setCustomer(Customer customer) { this.customer = customer; }
    }
}
