package cz.vutbr.fit.gja.l06.nplusone;

import cz.vutbr.fit.gja.l06.model.Customer;
import cz.vutbr.fit.gja.l06.model.Sale;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.math.BigDecimal;
import java.util.List;

/** Executes each query in a transaction so lazy collections can be initialized safely. */
@Stateless
public class NPlusOneService {
    @PersistenceContext(unitName = "gja") private EntityManager em;

    public void seed(String prefix) {
        for (int i = 1; i <= 3; i++) {
            Customer customer = new Customer(prefix + i);
            Sale sale = new Sale(BigDecimal.valueOf(i * 10L));
            customer.addSale(sale);
            em.persist(customer);
            em.persist(sale);
        }
    }

    public int loadLazy(String prefix) {
        List<Customer> customers = em.createQuery(
                        "select c from Customer c where c.name like :pattern", Customer.class)
                .setParameter("pattern", prefix + "%").getResultList();
        // PITFALL: LAZY does not prevent N+1 - it only delays it: each getSales() here
        // runs one extra SELECT per customer. JOIN FETCH below uses a single query.
        return customers.stream().mapToInt(c -> c.getSales().size()).sum();
    }

    public int loadFetch(String prefix) {
        List<Customer> customers = em.createQuery(
                        "select distinct c from Customer c left join fetch c.sales where c.name like :pattern",
                        Customer.class)
                .setParameter("pattern", prefix + "%").getResultList();
        return customers.stream().mapToInt(c -> c.getSales().size()).sum();
    }
}
