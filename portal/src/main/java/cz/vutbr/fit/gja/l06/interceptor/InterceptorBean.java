package cz.vutbr.fit.gja.l06.interceptor;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

/**
 * <b>L06-E15 - Hibernate Interceptor</b>
 * <p><b>Demonstrates:</b> callbacks on persist, load, dirty flush and remove.</p>
 * <p><b>Slides:</b> GJAe lecture 6, interceptors.</p>
 * <p><b>Try it:</b> run the page and inspect the callback list.</p>
 * <p><b>Pitfall:</b> callback names and signatures changed; do not extend EmptyInterceptor.</p>
 */
@Named("l06Interceptor")
@RequestScoped
@Transactional
public class InterceptorBean {
    @PersistenceContext(unitName = "gja") private EntityManager em;
    private String result = "Press Run to see interceptor callbacks.";

    public void run() {
        TraceInterceptor trace = new TraceInterceptor();
        SessionFactory factory = em.unwrap(Session.class).getSessionFactory();
        try (Session session = factory.withOptions().interceptor(trace).openSession()) {
            session.joinTransaction();
            InterceptedNote note = new InterceptedNote("created");
            session.persist(note);
            session.flush();
            Long id = note.getId();
            session.clear();
            InterceptedNote loaded = session.find(InterceptedNote.class, id);
            loaded.setText("changed");
            session.flush();
            session.remove(loaded);
            session.flush();
            result = String.join("\n", trace.events());
        }
    }

    public String getResult() { return result; }
}
