package cz.vutbr.fit.gja.l01.el;

/**
 * <b>Item JavaBean Model</b>
 *
 * <p><b>Demonstrates:</b> Standard JavaBean structure with properties, getters, and setters.</p>
 */
public class Item {
    private String name;
    private double price;
    private boolean active;

    public Item(String name, double price, boolean active) {
        this.name = name;
        this.price = price;
        this.active = active;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}