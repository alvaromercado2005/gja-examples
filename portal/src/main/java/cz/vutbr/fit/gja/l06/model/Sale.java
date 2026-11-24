package cz.vutbr.fit.gja.l06.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Shared sale entity whose customer field owns the database relationship.
 *
 * <p><b>Demonstrates:</b> the foreign-key-owning side of many-to-one.</p>
 * <p><b>Slides:</b> GJAe lecture 6, entity relationships.</p>
 * <p><b>Try it:</b> persist a sale in the relationship demo and inspect gja_sale.customer_id.</p>
 * <p><b>Pitfall:</b> only adding a Sale to Customer.sales leaves the FK unchanged.</p>
 */
@Entity
@Table(name = "gja_sale")
public class Sale implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal total;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    protected Sale() {
    }

    public Sale(BigDecimal total) {
        this.total = total;
    }

    public Long getId() { return id; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}
