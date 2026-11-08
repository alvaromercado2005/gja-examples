package cz.vutbr.fit.gja.jpase.smoke;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Proves that JPA, Hibernate and H2 work outside the server: stores one row and counts it.
 * Run: {@code mvn -pl jpa-se compile exec:java -Dexec.args="SMOKE"}
 */
public final class SmokeCheck {

    private SmokeCheck() {
    }

    /** Runs the check and prints the result. */
    public static void run() {
        // "jpa-se" is the persistence unit in src/main/resources/META-INF/persistence.xml.
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-se");
             EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(new SmokeNote("JPA in Java SE works"));
            em.getTransaction().commit();

            Long count = em.createQuery("select count(n) from SmokeNote n", Long.class).getSingleResult();
            System.out.println("OK - rows in SmokeNote: " + count);
        }
    }
}
