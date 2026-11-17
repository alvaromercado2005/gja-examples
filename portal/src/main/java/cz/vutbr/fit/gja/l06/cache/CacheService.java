package cz.vutbr.fit.gja.l06.cache;

import jakarta.ejb.Stateless;
import jakarta.persistence.CacheRetrieveMode;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.Session;

import java.util.Map;

/** Separate container transactions make second-level cache behavior observable. */
@Stateless
public class CacheService {
    @PersistenceContext(unitName = "gja") private EntityManager em;

    public Long create() {
        CachedNote note = new CachedNote("cache example");
        em.persist(note);
        em.flush();
        return note.getId();
    }

    public boolean sameContext(Long id) {
        return em.find(CachedNote.class, id) == em.find(CachedNote.class, id);
    }

    public String read(Long id) {
        return em.find(CachedNote.class, id).getText();
    }

    public void readBypass(Long id) {
        em.find(CachedNote.class, id,
                Map.of("jakarta.persistence.cache.retrieveMode", CacheRetrieveMode.BYPASS));
    }

    public String queryCached(Long id) {
        return em.unwrap(Session.class)
                .createSelectionQuery("from CachedNote n where n.id = :id", CachedNote.class)
                .setParameter("id", id)
                .setCacheable(true)
                .getSingleResult().getText();
    }
}
