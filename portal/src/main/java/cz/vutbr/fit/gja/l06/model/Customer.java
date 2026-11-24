package cz.vutbr.fit.gja.l06.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Shared customer entity for the persistence and UI examples.
 *
 * <p><b>Demonstrates:</b> the inverse side of a bidirectional one-to-many association.</p>
 * <p><b>Slides:</b> GJAe lecture 6, entity relationships.</p>
 * <p><b>Try it:</b> use the relationship demo and inspect the generated SQL.</p>
 * <p><b>Pitfall:</b> changing only this inverse collection does not update the foreign key.</p>
 */
@Entity
@Table(name = "gja_customer")
@NamedQuery(name = "Customer.byName", query = "select c from Customer c where c.name = :name")
public class Customer implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private List<Sale> sales = new ArrayList<>();

    protected Customer() {
    }

    public Customer(String name) {
        this.name = name;
    }

    public void addSale(Sale sale) {
        // The owning side controls the FK; keep both Java references in sync.
        sales.add(sale);
        sale.setCustomer(this);
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Sale> getSales() { return sales; }
}
