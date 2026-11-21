package cz.vutbr.fit.gja.l04.cart;

import jakarta.annotation.PreDestroy;
import jakarta.ejb.PostActivate;
import jakarta.ejb.PrePassivate;
import jakarta.ejb.Remove;
import jakarta.ejb.Stateful;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <b>L04-E02 - Stateful Session Bean: shopping cart</b>
 *
 * <p><b>Demonstrates:</b> a {@code @Stateful} EJB keeps its instance fields alive
 * between calls for <em>one specific client</em>. The container may passivate
 * (serialize) the bean to disk when memory is low and reactivate it on the next
 * call — {@link #onPassivate()} and {@link #onActivate()} make this visible.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides on Stateful EJB.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Stateful cart, add a few items and notice
 * that the list survives across button clicks (the same instance serves you).
 * Press "Checkout" to call the {@code @Remove} method and destroy the bean;
 * the log shows {@code @PreDestroy} firing immediately after.</p>
 *
 * <p><b>Pitfall:</b> a {@code @Stateful} bean is tied to one client and consumes
 * server memory for as long as it lives. Always call a {@code @Remove} method
 * (or set a timeout) to avoid memory leaks. With {@code @RequestScoped} CDI
 * beans this is easy to forget because the injected proxy keeps the EJB alive
 * beyond the request.</p>
 *
 * @see jakarta.ejb.Stateful
 * @see jakarta.ejb.Remove
 */
@Stateful
public class CartBean {

    // The cart contents — survives across calls because this is @Stateful.
    private final List<String> items = new ArrayList<>();

    // Lifecycle events are appended here so the page can display them.
    private final List<String> lifecycleLog = new ArrayList<>();

    // -------------------------------------------------------------------------
    // Business methods
    // -------------------------------------------------------------------------

    /** Adds one item to the cart. */
    public void addItem(String item) {
        items.add(item);
    }

    /** Removes the last item, or does nothing if the cart is empty. */
    public void removeLastItem() {
        if (!items.isEmpty()) {
            items.remove(items.size() - 1);
        }
    }

    /** Returns an unmodifiable snapshot of the current cart contents. */
    public List<String> getItems() {
        return Collections.unmodifiableList(items);
    }

    /**
     * Finalises the order and destroys this bean instance.
     *
     * <p>{@code @Remove} tells the container to discard this instance after the
     * method returns. {@code @PreDestroy} fires first, then the instance is gone.</p>
     */
    @Remove
    public String checkout() {
        lifecycleLog.add("checkout() called — @Remove method, bean will be destroyed");
        return "Order placed for: " + items;
    }

    public List<String> getLifecycleLog() {
        return Collections.unmodifiableList(lifecycleLog);
    }

    // -------------------------------------------------------------------------
    // Lifecycle callbacks (shown in the page log to make them visible)
    // -------------------------------------------------------------------------

    /**
     * Called by the container just BEFORE it serialises this bean to disk
     * (passivation). Close any non-serialisable resources here (open files,
     * sockets, DB connections).
     */
    @PrePassivate
    void onPassivate() {
        lifecycleLog.add("@PrePassivate: container is serialising this bean to disk");
    }

    /**
     * Called by the container just AFTER it deserialises this bean back into
     * memory (activation). Re-open any resources closed in onPassivate().
     */
    @PostActivate
    void onActivate() {
        lifecycleLog.add("@PostActivate: bean restored from disk — same state as before");
    }

    /** Fires when the container finally destroys this instance (after @Remove or timeout). */
    @PreDestroy
    void onDestroy() {
        lifecycleLog.add("@PreDestroy: bean instance is being destroyed");
    }
}
