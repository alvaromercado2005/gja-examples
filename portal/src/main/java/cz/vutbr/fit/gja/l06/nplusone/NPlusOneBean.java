package cz.vutbr.fit.gja.l06.nplusone;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;

import java.util.UUID;

/**
 * <b>L06-EXT - N+1 queries</b>
 * <p><b>Demonstrates:</b> lazy collection loading versus one JOIN FETCH query.</p>
 * <p><b>Slides:</b> GJA 7 (L06), slides 25-27 (basis for this extension).</p>
 * <p><b>Try it:</b> run the page and compare SQL statement counts.</p>
 * <p><b>Pitfall:</b> LAZY does not mean efficient when iterating a collection per row.</p>
 */
@Named("l06NPlusOne")
@RequestScoped
public class NPlusOneBean {
    @EJB private NPlusOneService service;
    @PersistenceUnit(unitName = "gja") private EntityManagerFactory emf;
    private String result = "Press Run to compare SQL statement counts.";

    public void run() {
        String prefix = "Nplus1-" + UUID.randomUUID().toString().substring(0, 8) + "-";
        service.seed(prefix);
        Statistics stats = emf.unwrap(SessionFactory.class).getStatistics();
        stats.setStatisticsEnabled(true);
        stats.clear();
        int lazySales = service.loadLazy(prefix);
        long lazyStatements = stats.getPrepareStatementCount();
        stats.clear();
        int fetchSales = service.loadFetch(prefix);
        long fetchStatements = stats.getPrepareStatementCount();
        result = "Lazy: " + lazySales + " sales, " + lazyStatements + " SQL statements"
                + "\nJOIN FETCH: " + fetchSales + " sales, " + fetchStatements + " SQL statement(s)";
    }

    public String getResult() { return result; }
}
