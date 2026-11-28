package cz.vutbr.fit.gja.l04.cart;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.ejb.PostActivate;
import jakarta.ejb.PrePassivate;
import jakarta.ejb.Remove;
import jakarta.ejb.Stateful;
import jakarta.inject.Inject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <b>L04-E02 - Stateful Session Bean: shopping cart</b>
 *
 * <p><b>Demonstrates:</b> a {@code @Stateful} EJB keeps its instance fields alive
 * between calls for <em>one specific client</em>. Lifecycle callbacks
 * ({@code @PostConstruct}, {@code @PrePassivate}, {@code @PostActivate}, and
 * {@code @PreDestroy}) are recorded in an external {@link CartLifecycleLogBean}
 * so they remain visible in the UI even after {@code @Remove} destroys the bean.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides 10–13.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Stateful cart, add a few items and notice
 * that the list survives across button clicks (the same instance serves you).
 * Press "Checkout (@Remove)" to destroy the bean; the log shows {@code checkout()},
 * {@code @Remove}, and {@code @PreDestroy} firing immediately after.</p>
 *
 * <p><b>Pitfall:</b> a {@code @Stateful} bean is tied to one client and consumes
 * server memory for as long as it lives. Always call a {@code @Remove} method
 * (or set a timeout) to avoid memory leaks, and never keep its lifecycle log
 * inside the stateful bean itself because {@code @PreDestroy} runs right as the
 * instance is discarded.</p>
 *
 * @see jakarta.ejb.Stateful
 * @see jakarta.ejb.Remove
 */
@Stateful
public class CartBean {

    // The cart contents — survives across calls because this is @Stateful.
    private final List<String> items = new ArrayList<>();

    // External @SessionScoped log so @PreDestroy remains visible after @Remove destroys this instance.
    @Inject
    private CartLifecycleLogBean logBean;

    private String beanTag() {
        return "CartBean@" + Integer.toHexString(System.identityHashCode(this));
    }

    // -------------------------------------------------------------------------
    // Business methods
    // -------------------------------------------------------------------------

    /** Adds one item to the cart. */
    public void addItem(String item) {
        items.add(item);
        logBean.log("addItem(\"" + item + "\") on " + beanTag() + " -> size=" + items.size());
    }

    /** Removes the last item, or does nothing if the cart is empty. */
    public void removeLastItem() {
        if (!items.isEmpty()) {
            String removed = items.remove(items.size() - 1);
            logBean.log("removeLast(\"" + removed + "\") on " + beanTag() + " -> size=" + items.size());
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
     * method returns. {@code @PreDestroy} fires immediately after, then the instance is gone.</p>
     */
    @Remove
    public String checkout() {
        logBean.log("checkout() called on " + beanTag() + " -> @Remove triggered (bean will be destroyed)");
        return "Order placed for: " + items;
    }

    // -------------------------------------------------------------------------
    // Lifecycle callbacks (recorded externally so @PreDestroy is visible after @Remove)
    // -------------------------------------------------------------------------

    /** Fires once when the container instantiates this stateful bean for the client session. */
    @PostConstruct
    void onCreate() {
        logBean.log("@PostConstruct: created " + beanTag() + " for this client session");
    }

    /**
     * Called by the container just BEFORE it serialises this bean to disk
     * (passivation). Close any non-serialisable resources here.
     */
    @PrePassivate
    void onPassivate() {
        logBean.log("@PrePassivate: container is serialising " + beanTag() + " to disk");
    }

    /**
     * Called by the container just AFTER it deserialises this bean back into
     * memory (activation). Re-open any resources closed in onPassivate().
     */
    @PostActivate
    void onActivate() {
        logBean.log("@PostActivate: restored " + beanTag() + " from disk — same state as before");
    }

    /** Fires when the container destroys this instance (immediately after @Remove or timeout). */
    @PreDestroy
    void onDestroy() {
        logBean.log("@PreDestroy: " + beanTag() + " destroyed and removed from container");
    }
}