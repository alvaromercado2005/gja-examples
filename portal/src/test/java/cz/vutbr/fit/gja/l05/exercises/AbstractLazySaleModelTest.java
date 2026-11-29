package cz.vutbr.fit.gja.l05.exercises;

import cz.vutbr.fit.gja.l06.model.Customer;
import cz.vutbr.fit.gja.l06.model.Sale;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.primefaces.model.SortOrder;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Shared JUnit 5 verification suite for exercise L05-X01.
 * Executed against both the sample solution (enabled) and the student exercise (once enabled).
 */
abstract class AbstractLazySaleModelTest {

    private RecordingSaleGateway gateway;
    private LazyDataModel<Sale> model;

    protected abstract LazyDataModel<Sale> createModel(LazySaleGateway gateway);

    @BeforeEach
    void setUp() {
        gateway = new RecordingSaleGateway();
        model = createModel(gateway);
    }

    @Test
    @DisplayName("Step 1: count() returns matching row total with and without filter")
    void countRespectsFilter() {
        assertEquals(25, model.count(Map.of()));

        FilterMeta aliceFilter = FilterMeta.builder()
                .field("customer.name")
                .filterValue("Alice")
                .build();
        assertEquals(13, model.count(Map.of("customer.name", aliceFilter)));
    }

    @Test
    @DisplayName("Step 2a: load() forwards first and pageSize to gateway without full fetch")
    void loadPaginatesUsingFirstAndPageSize() {
        List<Sale> page = model.load(10, 5, Map.of(), Map.of());

        assertEquals(5, page.size());
        assertEquals(10, gateway.lastFirst);
        assertEquals(5, gateway.lastPageSize);
        assertEquals("id", gateway.lastSortField);
        assertEquals(true, gateway.lastAscending);
    }

    @Test
    @DisplayName("Step 2b: load() forwards sortBy and filterBy metadata accurately")
    void loadForwardsSortAndFilter() {
        SortMeta sortByTotalDesc = SortMeta.builder()
                .field("total")
                .order(SortOrder.DESCENDING)
                .build();
        FilterMeta filterBob = FilterMeta.builder()
                .field("customer.name")
                .filterValue("Bob")
                .build();

        List<Sale> page = model.load(0, 4,
                Map.of("total", sortByTotalDesc),
                Map.of("customer.name", filterBob));

        assertEquals(4, page.size());
        assertEquals("total", gateway.lastSortField);
        assertEquals(false, gateway.lastAscending);
        assertEquals("Bob", gateway.lastFilter);
        assertEquals("Bob", page.get(0).getCustomer().getName());
    }

    private static final class RecordingSaleGateway implements LazySaleGateway {

        private final List<Sale> store = new ArrayList<>();
        private int lastFirst = -1;
        private int lastPageSize = -1;
        private String lastSortField;
        private boolean lastAscending;
        private String lastFilter;

        RecordingSaleGateway() {
            Customer alice = new Customer("Alice");
            Customer bob = new Customer("Bob");
            for (int i = 1; i <= 25; i++) {
                Sale sale = new Sale(BigDecimal.valueOf(i * 10L));
                if (i % 2 == 1) {
                    alice.addSale(sale);
                } else {
                    bob.addSale(sale);
                }
                store.add(sale);
            }
        }

        @Override
        public long countMatching(String customerFilter) {
            return filterStream(customerFilter).size();
        }

        @Override
        public List<Sale> fetchPage(int first,
                                    int pageSize,
                                    String sortField,
                                    boolean ascending,
                                    String customerFilter) {
            this.lastFirst = first;
            this.lastPageSize = pageSize;
            this.lastSortField = sortField;
            this.lastAscending = ascending;
            this.lastFilter = customerFilter;

            List<Sale> matching = new ArrayList<>(filterStream(customerFilter));
            if ("total".equals(sortField)) {
                Comparator<Sale> cmp = Comparator.comparing(Sale::getTotal);
                matching.sort(ascending ? cmp : cmp.reversed());
            }
            int from = Math.min(first, matching.size());
            int to = Math.min(first + pageSize, matching.size());
            return matching.subList(from, to);
        }

        private List<Sale> filterStream(String customerFilter) {
            if (customerFilter == null || customerFilter.isBlank()) {
                return store;
            }
            String needle = customerFilter.trim().toLowerCase(Locale.ROOT);
            return store.stream()
                    .filter(s -> s.getCustomer().getName().toLowerCase(Locale.ROOT).contains(needle))
                    .toList();
        }
    }
}