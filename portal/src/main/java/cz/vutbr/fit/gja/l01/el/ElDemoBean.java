package cz.vutbr.fit.gja.l01.el;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

/**
 * <b>L01-E08 - JavaBeans, EL, and JSTL</b>
 *
 * <p><b>Demonstrates:</b> Using JavaBeans with Unified Expression Language (${} vs #{}) and JSTL tags like c:forEach and c:if.</p>
 * <p><b>Slides:</b> GJA 1 (Servlets and Java Server Pages), slides 57-69.</p>
 * <p><b>Try it:</b> Inspect the rendered list and notice how EL evaluates properties from the JavaBean.</p>
 * <p><b>Pitfall:</b> ${} evaluates immediately (one-time read), whereas #{} evaluates lazily/deferred (essential for JSF value bindings and form updates).</p>
 */
@Named("l01ElBean")
@RequestScoped
public class ElDemoBean {
    // PITFALL: in a Facelets (.xhtml) page ${} in plain text is evaluated at render time just
    // like #{}; the immediate/deferred difference is visible in JSP and in input components,
    // which need #{} because they also call the setter on submit.
    // Also: c:forEach runs when the view is BUILT, before components like h:outputText render.
    private String message = "Hello from CDI Bean via Expression Language!";
    private List<Item> items;

    public ElDemoBean() {
        items = new ArrayList<>();
        items.add(new Item("Laptop", 1200.0, true));
        items.add(new Item("Mouse", 25.0, true));
        items.add(new Item("Keyboard", 75.0, false));
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public List<Item> getItems() { return items; }
}