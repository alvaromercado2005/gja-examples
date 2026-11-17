package cz.vutbr.fit.gja.l06.exercises.solution;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

/** Sample answer for L06-X01. */
public final class CustomerSaleSolution {
    private CustomerSaleSolution() { }

    public static class Customer {
        @OneToMany(mappedBy = "customer")
        private List<Sale> sales = new ArrayList<>();
        public List<Sale> getSales() { return sales; }
        public void addSale(Sale sale) {
            sales.add(sale);
            sale.setCustomer(this);
        }
    }

    public static class Sale {
        @ManyToOne
        @JoinColumn(name = "customer_id")
        private Customer customer;
        public Customer getCustomer() { return customer; }
        public void setCustomer(Customer customer) { this.customer = customer; }
    }
}
