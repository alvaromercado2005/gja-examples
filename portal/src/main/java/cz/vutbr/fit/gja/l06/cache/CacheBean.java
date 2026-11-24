package cz.vutbr.fit.gja.l06.cache;

import jakarta.enterprise.context.RequestScoped;
import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;

/**
 * <b>L06-E14 - First- and second-level cache</b>
 * <p><b>Demonstrates:</b> identity in one context, L2 hits across clears and cache bypass.</p>
 * <p><b>Slides:</b> GJAe lecture 6, caching.</p>
 * <p><b>Try it:</b> run the page and compare cache statistics with the SQL log.</p>
 * <p><b>Pitfall:</b> clearing the EntityManager only clears its first-level cache.</p>
 */
@Named("l06Cache")
@RequestScoped
public class CacheBean {
    @EJB private CacheService service;
    @PersistenceUnit(unitName = "gja") private EntityManagerFactory emf;
    private String result = "Press Run to compare cache levels.";

    public void run() {
        Long id = service.create();
        SessionFactory factory = emf.unwrap(SessionFactory.class);
        Statistics stats = factory.getStatistics();
        stats.setStatisticsEnabled(true);
        // PITFALL: em.clear() only empties the first-level cache; the second-level cache
        // is evicted through EntityManagerFactory.getCache().
        emf.getCache().evict(CachedNote.class, id);
        stats.clear();
        boolean same = service.sameContext(id);
        String fromL2 = service.read(id);
        long hits = stats.getSecondLevelCacheHitCount();
        service.readBypass(id);
        stats.clear();
        service.queryCached(id);
        service.queryCached(id);
        long queryHits = stats.getQueryCacheHitCount();
        result = "Same Java object in first-level cache: " + same
                + "\nSecond-level cache hits across transactions: " + hits
                + "\nSecond-level result: " + fromL2
                + "\nQuery cache hits on repeated HQL: " + queryHits
                + "\nBYPASS forces a database read (inspect SQL log).";
    }

    public String getResult() { return result; }
}
