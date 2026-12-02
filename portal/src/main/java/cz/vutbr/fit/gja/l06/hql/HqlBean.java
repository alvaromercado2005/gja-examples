package cz.vutbr.fit.gja.l06.hql;

import cz.vutbr.fit.gja.l06.model.Customer;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.hibernate.Session;

import java.util.List;
import java.util.UUID;

/**
 * <b>L06-E11 - Hibernate Query Language</b>
 * <p><b>Demonstrates:</b> selection, sorting, DTO projection, aggregation and mutation.</p>
 * <p><b>Slides:</b> GJA 7 (L06), slides 55-62.</p>
 * <p><b>Try it:</b> run the page and inspect results plus SQL in the WildFly log.</p>
 * <p><b>Pitfall:</b> HQL names entities and properties, not SQL tables and columns.</p>
 */
@Named("l06Hql")
@RequestScoped
@Transactional
public class HqlBean {
    @PersistenceContext(unitName = "gja") private EntityManager em;
    private String result = "Press Run to execute HQL queries.";

    public void run() {
        String prefix = "HQL-" + UUID.randomUUID().toString().substring(0, 8);
        em.persist(new Customer(prefix + "-A"));
        em.persist(new Customer(prefix + "-B"));
        em.flush();
        Session session = em.unwrap(Session.class);
        List<String> names = session.createSelectionQuery(
                "select c.name from Customer c where c.name like :pattern order by c.name desc", String.class)
                .setParameter("pattern", prefix + "%").setMaxResults(2).getResultList();
        List<CustomerName> dto = session.createSelectionQuery(
                "select new cz.vutbr.fit.gja.l06.hql.CustomerName(c.id, c.name) "
                        + "from Customer c where c.name like :pattern", CustomerName.class)
                .setParameter("pattern", prefix + "%").getResultList();
        Long count = session.createSelectionQuery(
                "select count(c) from Customer c where c.name like :pattern", Long.class)
                .setParameter("pattern", prefix + "%").getSingleResult();
        // PITFALL: a MutationQuery updates the database directly and bypasses entities
        // already held in the persistence context - they keep their old values.
        int updated = session.createMutationQuery(
                "update Customer c set c.name = :replacement where c.name = :old")
                .setParameter("replacement", prefix + "-changed")
                .setParameter("old", prefix + "-A").executeUpdate();
        result = "Sorted names: " + names + "\nDTO projection: " + dto
                + "\nAggregate count: " + count + "\nMutationQuery updated: " + updated;
    }

    public String getResult() { return result; }
}
