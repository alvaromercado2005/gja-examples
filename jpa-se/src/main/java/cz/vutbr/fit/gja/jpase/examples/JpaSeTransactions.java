package cz.vutbr.fit.gja.jpase.examples;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * <b>L06-E08 - JPA in Java SE</b>
 * <p><b>Demonstrates:</b> explicit EntityManagerFactory and RESOURCE_LOCAL transactions.</p>
 * <p><b>Slides:</b> GJAe lecture 6, JPA bootstrap and transactions.</p>
 * <p><b>Try it:</b> run the launcher with L06-E08 and compare committed and rolled-back rows.</p>
 * <p><b>Pitfall:</b> Java SE does not provide a container-managed transaction.</p>
 */
public final class JpaSeTransactions {
    private JpaSeTransactions() { }

    public static void run() {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-se");
             EntityManager em = emf.createEntityManager()) {
            // PITFALL: in Java SE (RESOURCE_LOCAL) nobody starts or ends the transaction for
            // you - forget commit() and the changes are lost.
            em.getTransaction().begin();
            em.persist(new JpaNote("committed"));
            em.getTransaction().commit();

            em.getTransaction().begin();
            em.persist(new JpaNote("rolled back"));
            em.getTransaction().rollback();

            long count = em.createQuery("select count(n) from JpaNote n", Long.class).getSingleResult();
            System.out.println("L06-E08: committed rows = " + count + " (expected 1)");
            if (count != 1) throw new IllegalStateException("Rollback did not restore the database");
        }
    }
}
