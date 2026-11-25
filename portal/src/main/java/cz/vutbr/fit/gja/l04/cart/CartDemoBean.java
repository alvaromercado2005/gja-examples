package cz.vutbr.fit.gja.l04.cart;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

/**
 * <b>L04-E02 - Stateful Session Bean: shopping cart (demo backing bean)</b>
 *
 * <p><b>Demonstrates:</b> routing UI actions from JSF to a {@code @Stateful} EJB
 * while reading lifecycle callbacks from an external {@link CartLifecycleLogBean}
 * so the log stays intact after {@code @Remove} destroys the EJB.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides 10–13.</p>
 *
 * <p><b>Try it:</b> add items, click "Checkout (@Remove)", and verify that
 * {@code @PostConstruct}, {@code addItem}, {@code checkout}, {@code @Remove}, and
 * {@code @PreDestroy} all remain visible in the log box.</p>
 *
 * <p><b>Pitfall:</b> after {@code @Remove} completes, calling any business method
 * on the injected {@code @EJB} proxy throws {@code jakarta.ejb.NoSuchEJBException}.
 * Always guard the UI with a flag ({@code checkedOut}) so no further EJB methods
 * are invoked once removed.</p>
 *
 * @see CartBean
 * @see CartLifecycleLogBean
 */
@Named("l04CartDemoBean")
@SessionScoped
public class CartDemoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    // @EJB on a @SessionScoped bean: the proxy keeps the @Stateful EJB alive
    // for the whole session — one CartBean per user session, just like a real cart.
    @EJB
    private CartBean cart;

    @Inject
    private CartLifecycleLogBean logBean;

    private String newItem = "";
    private String checkoutMessage;
    private boolean checkedOut = false;

    // -------------------------------------------------------------------------
    // UI actions
    // -------------------------------------------------------------------------

    /** Called by the "Add item" button. */
    public void addItem() {
        if (!checkedOut && newItem != null && !newItem.isBlank()) {
            cart.addItem(newItem.trim());
            newItem = "";
        }
    }

    /** Called by the "Remove last" button. */
    public void removeLast() {
        if (!checkedOut) {
            cart.removeLastItem();
        }
    }

    /**
     * Called by the "Checkout (@Remove)" button.
     * After this, the @Stateful bean is destroyed and cannot be called again,
     * while the external CartLifecycleLogBean preserves the @PreDestroy log entry.
     */
    public void checkout() {
        if (!checkedOut) {
            checkoutMessage = cart.checkout();
            checkedOut = true;
            // PITFALL: after @Remove the EJB reference is invalid. Any further call
            // would throw jakarta.ejb.NoSuchEJBException. The UI hides the cart
            // panel after checkout to prevent accidental access.
        }
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    public List<String> getItems() {
        return checkedOut ? List.of() : cart.getItems();
    }

    public List<String> getLifecycleLog() {
        return logBean.getEntries();
    }

    public String getLifecycleLogText() {
        return String.join("\n", logBean.getEntries());
    }

    public String getNewItem() { return newItem; }
    public void setNewItem(String newItem) { this.newItem = newItem; }
    public String getCheckoutMessage() { return checkoutMessage; }
    public boolean isCheckedOut() { return checkedOut; }
    public boolean isCartEmpty() { return !checkedOut && cart.getItems().isEmpty(); }
}