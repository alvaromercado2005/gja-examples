package cz.vutbr.fit.gja.l05.datatable;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * <b>L05-E02 - PrimeFaces DataTable: Sorting, Filtering, Pagination and Selection</b>
 *
 * <p><b>Demonstrates:</b> client/server in-memory {@code <p:dataTable>} features in
 * PrimeFaces 14: column sorting ({@code sortBy}), per-column text and dropdown
 * filtering ({@code filterBy} + {@code filteredValue}), pagination
 * ({@code paginator="true"}), and single-row selection ({@code selectionMode="single"}
 * with {@code <p:ajax event="rowSelect"/>}).</p>
 *
 * <p><b>Slides:</b> GJA 5 (PrimeFaces), slides 18–23.</p>
 *
 * <p><b>Try it:</b> click column headers to sort, type in the Name filter or pick a
 * Category, switch pages, and click rows to see {@code rowSelect} events logged in
 * {@code gja-log}.</p>
 *
 * <p><b>Pitfall:</b> omitting {@code rowKey="#{item.id}"} on {@code <p:dataTable>}
 * or forgetting {@code <p:ajax event="rowSelect" update="..."/>} prevents PrimeFaces
 * from mapping the clicked HTML row back to the Java object on the server.</p>
 */
@Named("l05TableBean")
@ViewScoped
public class L05TableBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    private List<ProductItem> products;
    private List<ProductItem> filteredProducts;
    private ProductItem selectedProduct;
    private final List<String> eventLog = new ArrayList<>();

    @PostConstruct
    public void init() {
        // PITFALL: PrimeFaces sorts this list in place when a column header is clicked, so it
        // must be mutable - List.of(...) alone throws UnsupportedOperationException on sort.
        products = new ArrayList<>(List.of(
                new ProductItem(1L, "HW-101", "Mechanical Keyboard", "Hardware", new BigDecimal("89.90"), 24),
                new ProductItem(2L, "HW-102", "Wireless Ergonomic Mouse", "Hardware", new BigDecimal("49.50"), 41),
                new ProductItem(3L, "HW-103", "27-inch 4K IPS Monitor", "Hardware", new BigDecimal("329.00"), 12),
                new ProductItem(4L, "HW-104", "USB-C Docking Station", "Hardware", new BigDecimal("119.00"), 18),
                new ProductItem(5L, "HW-105", "Noise-Cancelling Headset", "Hardware", new BigDecimal("159.00"), 15),
                new ProductItem(6L, "SW-201", "IntelliJ IDEA Ultimate License", "Software", new BigDecimal("169.00"), 50),
                new ProductItem(7L, "SW-202", "Enterprise VPN Subscription", "Software", new BigDecimal("59.00"), 100),
                new ProductItem(8L, "SW-203", "Cloud Backup 2TB Plan", "Software", new BigDecimal("99.00"), 75),
                new ProductItem(9L, "SW-204", "Database Profiler Pro", "Software", new BigDecimal("129.00"), 30),
                new ProductItem(10L, "BK-301", "Jakarta EE 10 in Action", "Books", new BigDecimal("44.99"), 19),
                new ProductItem(11L, "BK-302", "High-Performance Java Persistence", "Books", new BigDecimal("39.95"), 27),
                new ProductItem(12L, "BK-303", "Clean Architecture", "Books", new BigDecimal("34.50"), 33),
                new ProductItem(13L, "BK-304", "Designing Data-Intensive Apps", "Books", new BigDecimal("47.00"), 14),
                new ProductItem(14L, "AC-401", "Aluminum Laptop Stand", "Accessories", new BigDecimal("32.00"), 45),
                new ProductItem(15L, "AC-402", "Braided Thunderbolt 4 Cable", "Accessories", new BigDecimal("24.90"), 60),
                new ProductItem(16L, "AC-403", "Webcam Privacy Shutter Pack", "Accessories", new BigDecimal("9.99"), 120)
        ));
        // PITFALL: initialize filteredProducts with the full list (or leave null until first filter)
        // so the table renders all rows on initial page load.
        filteredProducts = new ArrayList<>(products);
        log("Loaded " + products.size() + " catalog products into @ViewScoped L05TableBean.");
    }

    public void onRowSelect(SelectEvent<ProductItem> event) {
        ProductItem item = event.getObject();
        log("rowSelect -> [" + item.getCode() + "] " + item.getName()
                + " (" + item.getCategory() + ", " + item.getPrice() + " EUR)");
    }

    public void onRowUnselect(UnselectEvent<ProductItem> event) {
        ProductItem item = event.getObject();
        log("rowUnselect -> cleared selection for [" + item.getCode() + "]");
    }

    public void logInteraction(String description) {
        int visibleCount = filteredProducts != null ? filteredProducts.size() : products.size();
        log(description + " (matching rows: " + visibleCount + ")");
    }

    public void clearSelection() {
        selectedProduct = null;
        log("Selection cleared manually.");
    }

    public void clearLog() {
        eventLog.clear();
    }

    private void log(String message) {
        eventLog.add("[" + LocalTime.now().format(TIME_FMT) + "] " + message);
    }

    public List<String> getCategories() {
        return List.of("Hardware", "Software", "Books", "Accessories");
    }

    public List<ProductItem> getProducts() { return products; }

    public List<ProductItem> getFilteredProducts() { return filteredProducts; }
    public void setFilteredProducts(List<ProductItem> filteredProducts) { this.filteredProducts = filteredProducts; }

    public ProductItem getSelectedProduct() { return selectedProduct; }
    public void setSelectedProduct(ProductItem selectedProduct) { this.selectedProduct = selectedProduct; }

    public String getEventLogText() { return String.join("\n", eventLog); }
}