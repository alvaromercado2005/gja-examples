package cz.vutbr.fit.gja.l04.cart;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <b>L04-E02 - External Session-Scoped Lifecycle Log for Stateful Cart</b>
 *
 * <p><b>Demonstrates:</b> storing lifecycle events outside a {@code @Stateful} EJB so
 * that {@code @Remove} and {@code @PreDestroy} remain visible in the UI after the
 * stateful bean instance has been destroyed by the container.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides 10–13.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Stateful cart, add a few items, then click
 * "Checkout (@Remove)" and inspect the log below — {@code @PreDestroy} stays visible
 * even though the {@code @Stateful} instance no longer exists.</p>
 *
 * <p><b>Pitfall:</b> storing a lifecycle log inside the {@code @Stateful} bean itself
 * makes {@code @PreDestroy} impossible to observe from JSF, because calling any getter
 * on the EJB proxy after {@code @Remove} throws {@code jakarta.ejb.NoSuchEJBException}.</p>
 */
@Named("l04CartLifecycleLogBean")
@SessionScoped
public class CartLifecycleLogBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    private final List<String> entries = new ArrayList<>();

    public void log(String event) {
        entries.add("[" + LocalTime.now().format(TIME_FMT) + "] " + event);
    }

    public List<String> getEntries() {
        return Collections.unmodifiableList(entries);
    }

    public void clear() {
        entries.clear();
    }
}