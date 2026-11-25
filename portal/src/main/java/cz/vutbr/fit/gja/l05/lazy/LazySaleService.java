package cz.vutbr.fit.gja.l05.lazy;

import cz.vutbr.fit.gja.l06.model.Customer;
import cz.vutbr.fit.gja.l06.model.Sale;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

/**
 * <b>L05-E03 - JPA Pagination Service for PrimeFaces LazyDataModel</b>
 *
 * <p><b>Demonstrates:</b> seeding 1,200 {@link Sale} rows linked to {@link Customer}
 * entities from {@code l06.model} and querying only one page at a time via
 * {@code TypedQuery.setFirstResult(int)} and {@code TypedQuery.setMaxResults(int)},
 * contrasted against loading the entire table eagerly into memory.</p>
 *
 * <p><b>Slides:</b> GJA 5 (PrimeFaces), slides 24–27 (DataTable Lazy Loading).</p>
 *
 * <p><b>Try it:</b> open Lecture 5 &gt; LazyDataModel, click through page numbers
 * or sort columns, and observe in {@code gja-log} that each page executes a bounded
 * {@code setFirstResult} / {@code setMaxResults} query instead of fetching all 1,200 rows.</p>
 *
 * <p><b>Pitfall:</b> {@link Sale#getCustomer()} is mapped with {@code FetchType.LAZY}.
 * Returning paginated {@code Sale} entities without {@code JOIN FETCH s.customer} causes
 * {@code org.hibernate.LazyInitializationException} when JSF renders
 * {@code #{sale.customer.name}} after the JTA transaction ends.</p>
 */
@Stateless
public class LazySaleService {

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    @PersistenceContext(unitName = "gja")
    private EntityManager em;

    /**
     * Populates H2 with {@code targetSales} rows across 30 customers if not already seeded.
     */
    public long ensureSeedData(int targetSales, List<String> log) {
        long existing = em.createQuery("SELECT COUNT(s) FROM Sale s", Long.class).getSingleResult();
        if (existing >= targetSales) {
            appendLog(log, "Database already holds " + existing + " Sale rows (ready for lazy paging).");
            return existing;
        }

        long startNs = System.nanoTime();
        int customerCount = 30;
        Customer[] customers = new Customer[customerCount];
        for (int c = 0; c < customerCount; c++) {
            Customer customer = new Customer(String.format("Customer #%02d", c + 1));
            em.persist(customer);
            customers[c] = customer;
        }

        int toCreate = (int) (targetSales - existing);
        for (int i = 1; i <= toCreate; i++) {
            BigDecimal total = BigDecimal.valueOf(12.50 + ((i * 7) % 480) * 1.35)
                    .setScale(2, RoundingMode.HALF_UP);
            Sale sale = new Sale(total);
            customers[i % customerCount].addSale(sale);
            em.persist(sale);

            if (i % 200 == 0) {
                em.flush();
            }
        }
        em.flush();

        double elapsedMs = (System.nanoTime() - startNs) / 1_000_000.0;
        long totalRows = existing + toCreate;
        appendLog(log, String.format(Locale.US,
                "Seeded %d Customer and %d Sale rows into H2 in %.1f ms (total=%d).",
                customerCount, toCreate, elapsedMs, totalRows));
        return totalRows;
    }

    /**
     * Counts matching rows for {@code LazyDataModel.count(...)}.
     */
    public long countSales(String customerFilter) {
        boolean hasFilter = customerFilter != null && !customerFilter.isBlank();
        String jpql = hasFilter
                ? "SELECT COUNT(s) FROM Sale s WHERE LOWER(s.customer.name) LIKE :filter"
                : "SELECT COUNT(s) FROM Sale s";
        TypedQuery<Long> query = em.createQuery(jpql, Long.class);
        if (hasFilter) {
            query.setParameter("filter", "%" + customerFilter.trim().toLowerCase(Locale.ROOT) + "%");
        }
        return query.getSingleResult();
    }

    /**
     * Loads a single page from the database using {@code setFirstResult} and {@code setMaxResults}.
     */
    public List<Sale> findSalesPage(int first,
                                    int pageSize,
                                    String sortField,
                                    boolean ascending,
                                    String customerFilter,
                                    List<String> log) {
        long startNs = System.nanoTime();
        boolean hasFilter = customerFilter != null && !customerFilter.isBlank();

        String orderBy = resolveOrderBy(sortField, ascending);
        // PITFALL: JOIN FETCH s.customer is mandatory here because Sale.customer is FetchType.LAZY;
        // without it, rendering #{sale.customer.name} in JSF throws LazyInitializationException.
        String jpql = "SELECT s FROM Sale s JOIN FETCH s.customer "
                + (hasFilter ? "WHERE LOWER(s.customer.name) LIKE :filter " : "")
                + "ORDER BY " + orderBy;

        TypedQuery<Sale> query = em.createQuery(jpql, Sale.class);
        if (hasFilter) {
            query.setParameter("filter", "%" + customerFilter.trim().toLowerCase(Locale.ROOT) + "%");
        }
        query.setFirstResult(first);
        query.setMaxResults(pageSize);

        List<Sale> page = query.getResultList();
        double elapsedMs = (System.nanoTime() - startNs) / 1_000_000.0;

        appendLog(log, String.format(Locale.US,
                "[LAZY QUERY] setFirstResult(%d), setMaxResults(%d) | ORDER BY %s%s -> fetched %d rows in %.2f ms",
                first,
                pageSize,
                orderBy,
                hasFilter ? " | filter='" + customerFilter.trim() + "'" : "",
                page.size(),
                elapsedMs));
        return page;
    }

    /**
     * Loads ALL rows into memory without pagination for direct comparison with LazyDataModel.
     */
    public List<Sale> findAllSalesEagerly(List<String> log) {
        long startNs = System.nanoTime();
        List<Sale> all = em.createQuery(
                "SELECT s FROM Sale s JOIN FETCH s.customer ORDER BY s.id ASC", Sale.class)
                .getResultList();
        double elapsedMs = (System.nanoTime() - startNs) / 1_000_000.0;

        appendLog(log, String.format(Locale.US,
                "[EAGER FULL LOAD] Loaded ALL %d rows into JVM heap at once in %.2f ms (no setFirstResult/setMaxResults).",
                all.size(), elapsedMs));
        return all;
    }

    private String resolveOrderBy(String sortField, boolean ascending) {
        String dir = ascending ? "ASC" : "DESC";
        if ("total".equals(sortField)) {
            return "s.total " + dir + ", s.id ASC";
        }
        if ("customer.name".equals(sortField)) {
            return "s.customer.name " + dir + ", s.id ASC";
        }
        return "s.id " + dir;
    }

    private void appendLog(List<String> log, String message) {
        log.add("[" + LocalTime.now().format(TIME_FMT) + "] " + message);
    }
}