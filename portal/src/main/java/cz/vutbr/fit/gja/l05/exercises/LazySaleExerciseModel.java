package cz.vutbr.fit.gja.l05.exercises;

import cz.vutbr.fit.gja.l06.model.Sale;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.primefaces.model.SortOrder;

import java.util.List;
import java.util.Map;

/**
 * <b>L05-X01 - Exercise: Implementing PrimeFaces LazyDataModel</b>
 *
 * <p><b>Demonstrates:</b> overriding {@link LazyDataModel#count(Map)} and
 * {@link LazyDataModel#load(int, int, Map, Map)} to translate PrimeFaces pagination,
 * sorting, and filtering metadata into paged repository calls.</p>
 *
 * <p><b>Slides:</b> GJA 5 (PrimeFaces), slides 24–27.</p>
 *
 * <p><b>Try it:</b> complete the two {@code TODO (L05-X01, step n)} methods below,
 * remove {@code @Disabled} in {@code LazySaleExerciseModelTest}, and run
 * {@code mvn -pl portal test}.</p>
 *
 * <p><b>Pitfall:</b> if {@code count()} returns {@code 0} (or a stale total that ignores
 * active filters), PrimeFaces renders an empty table or broken page links even when
 * {@code load()} returns rows.</p>
 */
public class LazySaleExerciseModel extends LazyDataModel<Sale> {

    private static final long serialVersionUID = 1L;

    private final transient LazySaleGateway gateway;

    public LazySaleExerciseModel(LazySaleGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public int count(Map<String, FilterMeta> filterBy) {
        // TODO (L05-X01, step 1): extract the optional "customer.name" filter from filterBy
        // (using extractCustomerFilter(filterBy)) and return (int) gateway.countMatching(filter).
        return 0;
    }

    @Override
    public List<Sale> load(int first,
                           int pageSize,
                           Map<String, SortMeta> sortBy,
                           Map<String, FilterMeta> filterBy) {
        // TODO (L05-X01, step 2): resolve sortField (default "id") and ascending (default true)
        // from sortBy (ignoring SortOrder.UNSORTED), extract the customer filter, and return
        // gateway.fetchPage(first, pageSize, sortField, ascending, customerFilter).
        // PITFALL: never load all rows and slice in memory; delegate first and pageSize to gateway.
        return List.of();
    }

    @Override
    public String getRowKey(Sale sale) {
        return sale != null && sale.getId() != null ? sale.getId().toString() : null;
    }

    protected String extractCustomerFilter(Map<String, FilterMeta> filterBy) {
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