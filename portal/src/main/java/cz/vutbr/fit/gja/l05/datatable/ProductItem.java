package cz.vutbr.fit.gja.l05.datatable;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <b>L05-E02 - Product Row Model for PrimeFaces DataTable</b>
 *
 * <p><b>Demonstrates:</b> a {@link Serializable} row model with a unique identifier
 * ({@link #getId()}) used as {@code rowKey} for single-row selection in
 * {@code <p:dataTable>}.</p>
 *
 * <p><b>Slides:</b> GJA 5 (PrimeFaces), slides 18–23 (DataTable).</p>
 *
 * <p><b>Try it:</b> open Lecture 5 &gt; PrimeFaces DataTable, sort by price or stock,
 * filter by category or name, and click any row to inspect its details.</p>
 *
 * <p><b>Pitfall:</b> PrimeFaces row selection requires both a unique {@code rowKey}
 * and {@link Serializable} row objects because {@code @ViewScoped} beans store the
 * selected item across AJAX postbacks.</p>
 */
public class ProductItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Long id;
    private final String code;
    private final String name;
    private final String category;
    private final BigDecimal price;
    private final int stock;

    public ProductItem(Long id, String code, String name, String category, BigDecimal price, int stock) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public BigDecimal getPrice() { return price; }
    public int getStock() { return stock; }
}