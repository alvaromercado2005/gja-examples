package cz.vutbr.fit.gja.l05.lazy;

import cz.vutbr.fit.gja.l06.model.Sale;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.primefaces.model.SortOrder;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <b>L05-E03 - PrimeFaces LazyDataModel Backing Bean</b>
 *
 * <p><b>Demonstrates:</b> implementing {@link LazyDataModel} ({@code count()} and
 * {@code load()}) so PrimeFaces {@code p:dataTable lazy="true"} requests only the
 * visible page from JPA instead of holding all 1,200 rows in memory.</p>
 *
 * <p><b>Slides:</b> GJA 5 (PrimeFaces), slides 24–27.</p>
 *
 * <p><b>Try it:</b> switch pages or sort columns in the LazyDataTable and watch
 * each interaction append one {@code setFirstResult}/{@code setMaxResults} entry
 * to the log; then click "Load all 1,200 rows eagerly" to compare.</p>
 *
 * <p><b>Pitfall:</b> forgetting {@code lazy="true"} on {@code <p:dataTable>} or
 * returning {@code 0} from {@code count()} disables pagination or hides all rows
 * even when {@code load()} returns data.</p>
 */
@Named("l05LazyDataModelBean")
@ViewScoped
public class L05LazyDataModelBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final int SEED_TARGET = 1200;

    @EJB
    private LazySaleService saleService;

    private LazyDataModel<Sale> lazyModel;
    private List<Sale> eagerSales = List.of();
    private long totalRowsInDb;
    private final List<String> queryLog = new ArrayList<>();

    @PostConstruct
    public void init() {
        totalRowsInDb = saleService.ensureSeedData(SEED_TARGET, queryLog);

        lazyModel = new LazyDataModel<>() {
            private static final long serialVersionUID = 1L;

            @Override
            public int count(Map<String, FilterMeta> filterBy) {
                String filter = extractCustomerFilter(filterBy);
                return (int) saleService.countSales(filter);
            }

            @Override
            public List<Sale> load(int first,
                                   int pageSize,
                                   Map<String, SortMeta> sortBy,
                                   Map<String, FilterMeta> filterBy) {
                String sortField = "id";
                boolean ascending = true;

                if (sortBy != null && !sortBy.isEmpty()) {
                    SortMeta meta = sortBy.values().iterator().next();
                    if (meta.getOrder() != SortOrder.UNSORTED) {
                        sortField = meta.getField();
                        ascending = meta.getOrder() == SortOrder.ASCENDING;
                    }
                }

                String filter = extractCustomerFilter(filterBy);
                // PITFALL: never load the whole table and call subList(first, first + pageSize)
                // in Java; pass first and pageSize directly to JPA setFirstResult/setMaxResults.
                return saleService.findSalesPage(first, pageSize, sortField, ascending, filter, queryLog);
            }

            @Override
            public String getRowKey(Sale sale) {
                return sale != null && sale.getId() != null ? sale.getId().toString() : null;
            }
        };
    }

    public void loadEagerComparison() {
        eagerSales = saleService.findAllSalesEagerly(queryLog);
    }

    public void clearLog() {
        queryLog.clear();
    }

    private String extractCustomerFilter(Map<String, FilterMeta> filterBy) {
        if (filterBy == null) {
            return null;
        }
        FilterMeta meta = filterBy.get("customer.name");
        if (meta == null || meta.getFilterValue() == null) {
            return null;
        }
        return meta.getFilterValue().toString();
    }

    public LazyDataModel<Sale> getLazyModel() {
        return lazyModel;
    }

    public List<Sale> getEagerSales() {
        return eagerSales;
    }

    public long getTotalRowsInDb() {
        return totalRowsInDb;
    }

    public String getQueryLogText() {
        return String.join("\n", queryLog);
    }
}