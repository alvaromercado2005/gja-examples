package cz.vutbr.fit.gja.jpase.examples;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * <b>L06-E09 - Hibernate native bootstrap</b>
 * <p><b>Demonstrates:</b> configuration, SessionFactory, Session and Transaction.</p>
 * <p><b>Slides:</b> GJAe lecture 6, native Hibernate objects.</p>
 * <p><b>Try it:</b> run the launcher with L06-E09 and inspect the generated SQL.</p>
 * <p><b>Pitfall:</b> the SessionFactory is expensive and is built once, not per query.</p>
 */
public final class HibernateBootstrap {
    private HibernateBootstrap() { }

    public static void run() {
        try (SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(NativeNote.class)
                .buildSessionFactory()) {
            try (Session session = factory.openSession()) {
                Transaction transaction = session.beginTransaction();
                try {
                    session.persist(new NativeNote("native Hibernate"));
                    // PITFALL: hbm.xml is a legacy mapping format in Hibernate 7; new code maps
                    // entities with annotations or a standard orm.xml.
                    session.persist(new NativeXmlNote("mapped by hbm.xml"));
                    transaction.commit();
                } catch (RuntimeException ex) {
                    transaction.rollback();
                    throw ex;
                }
            }
            try (Session session = factory.openSession()) {
                long count = session.createSelectionQuery("select count(n) from NativeNote n", Long.class)
                        .getSingleResult();
                System.out.println("L06-E09: native Hibernate rows = " + count);
                if (count != 1) throw new IllegalStateException("Unexpected row count");
                long xmlCount = session.createSelectionQuery("select count(n) from NativeXmlNote n", Long.class)
                        .getSingleResult();
                System.out.println("L06-E09: hbm.xml rows = " + xmlCount);
                if (xmlCount != 1) throw new IllegalStateException("XML mapping did not persist a row");
            }
        }
    }
}
