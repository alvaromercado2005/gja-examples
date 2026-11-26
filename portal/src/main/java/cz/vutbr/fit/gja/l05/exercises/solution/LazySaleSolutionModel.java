package cz.vutbr.fit.gja.l05.exercises.solution;

import cz.vutbr.fit.gja.l05.exercises.LazySaleGateway;
import cz.vutbr.fit.gja.l06.model.Sale;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.primefaces.model.SortOrder;

import java.util.List;
import java.util.Map;

/**
 * <b>L05-X01 - Sample Solution: Implementing PrimeFaces LazyDataModel</b>
 *
 * <p><b>Demonstrates:</b> complete reference implementation of {@code count()} and
 * {@code load()} delegating offset/limit pagination, sorting, and filtering to
 * {@link LazySaleGateway}.</p>
 *
 * <p><b>Slides:</b> GJA 5 (PrimeFaces), slides 24–27.</p>
 *
 * <p><b>Try it:</b> executed automatically by {@code LazySaleSolutionModelTest}
 * during {@code mvn test}.</p>
 *
 * <p><b>Pitfall:</b> when {@code sortBy} contains an entry with {@link SortOrder#UNSORTED},
 * fall back to the default sort column ({@code "id"}) instead of applying an unsorted order.</p>
 */
public class LazySaleSolutionModel extends LazyDataModel<Sale> {

    private static final long serialVersionUID = 1L;

    private final transient LazySaleGateway gateway;

    public LazySaleSolutionModel(LazySaleGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public int count(Map<String, FilterMeta> filterBy) {
        String filter = extractCustomerFilter(filterBy);
        return (int) gateway.countMatching(filter);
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
            if (meta != null && meta.getOrder() != null && meta.getOrder() != SortOrder.UNSORTED) {
                sortField = meta.getField();
                ascending = meta.getOrder() == SortOrder.ASCENDING;
            }
        }

        String filter = extractCustomerFilter(filterBy);
        // PITFALL: pass first and pageSize directly to the database gateway rather than
        // loading the full dataset into memory.
        return gateway.fetchPage(first, pageSize, sortField, ascending, filter);
    }

    @Override
    public String getRowKey(Sale sale) {
        return sale != null && sale.getId() != null ? sale.getId().toString() : null;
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
}