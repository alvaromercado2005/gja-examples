package cz.vutbr.fit.gja.l04.cart;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

/**
 * <b>L04-E02 - Stateful Session Bean: shopping cart (demo backing bean)</b>
 *
 * <p>CDI backing bean for the cart demo. Holds a reference to the {@link CartBean}
 * and routes UI actions to it. Uses {@code @SessionScoped} so the same cart
 * survives across page navigations within one browser session.</p>
 *
 * <p>{@code @SessionScoped} requires {@link Serializable} for the same reason as
 * {@code @ViewScoped}: the session may be passivated.</p>
 *
 * @see CartBean
 */
@Named("l04CartDemoBean")
@SessionScoped
public class CartDemoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    // @EJB on a @SessionScoped bean: the proxy keeps the @Stateful EJB alive
    // for the whole session — one CartBean per user session, just like a real cart.
    @EJB
    private CartBean cart;

    private String newItem = "";
    private String checkoutMessage;
    private boolean checkedOut = false;

    // -------------------------------------------------------------------------
    // UI actions
    // -------------------------------------------------------------------------

    /** Called by the "Add" button. */
    public void addItem() {
        if (newItem != null && !newItem.isBlank()) {
            cart.addItem(newItem.trim());
            newItem = "";
        }
    }

    /** Called by the "Remove last" button. */
    public void removeLast() {
        cart.removeLastItem();
    }

    /**
     * Called by the "Checkout" button.
     * After this, the @Stateful bean is destroyed and the cart cannot be used again.
     */
    public void checkout() {
        checkoutMessage = cart.checkout();
        checkedOut = true;
        // PITFALL: after @Remove the EJB reference is invalid. Any further call
        // would throw jakarta.ejb.NoSuchEJBException. The UI hides the cart
        // panel after checkout to prevent accidental access.
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    public List<String> getItems() {
        return checkedOut ? List.of() : cart.getItems();
    }

    public List<String> getLifecycleLog() {
        return checkedOut ? List.of() : cart.getLifecycleLog();
    }

    public String getLifecycleLogText() {
        return String.join("\n", getLifecycleLog());
    }

    public String getNewItem() { return newItem; }
    public void setNewItem(String newItem) { this.newItem = newItem; }
    public String getCheckoutMessage() { return checkoutMessage; }
    public boolean isCheckedOut() { return checkedOut; }
    public boolean isCartEmpty() { return !checkedOut && cart.getItems().isEmpty(); }
}
