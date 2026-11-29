package cz.vutbr.fit.gja.l02.cdi;

import java.io.Serializable;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 * <b>L02-E06 - CDI: injection order and scopes</b>
 *
 * <p><b>Demonstrates:</b> the order in which the container builds a bean (slide 17): 1. constructor
 * (the injected field is still {@code null}), 2. the injected fields are filled, 3. the initializer
 * methods ({@code @Inject} methods) run, 4. the {@code @PostConstruct} method runs.</p>
 *
 * <p><b>Slides:</b> GJA 2 (Testing, Maven and JAX), slide 17.</p>
 *
 * <p><b>Try it:</b> open Lecture 2 &gt; CDI Injection Order, press "Run CDI Demo"
 * and read the log: [1] is the constructor (field {@code null}), [2] covers steps 2 and 3 of the slide
 * (field injected, initializer method called: the field is set), [3] is {@code @PostConstruct}.</p>
 *
 * <p><b>Pitfall:</b> using an injected dependency inside the constructor throws a
 * {@code NullPointerException}: injection has not happened yet. Do that work in
 * {@code @PostConstruct}. Also, the slide warns that the call order of several initializer
 * methods is not portable, so never rely on it.</p>
 *
 * @see TaxCalculator
 */
@Named("l02OrderBean")
@SessionScoped
public class OrderBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private final StringBuilder log = new StringBuilder();
    private String logText = "Click 'Run CDI Demo' to start.";

    // Slide 17, step 2: the container fills this field after the constructor. It holds a client proxy
    // of an @ApplicationScoped bean, which is serializable, so a session-scoped bean may keep it.
    // The "serial" lint warning is a false alarm here: what is stored is the serializable client proxy.
    @SuppressWarnings("serial")
    @Inject
    private TaxCalculator taxCalculator;

    public OrderBean() {
        // Slide 17, step 1: the constructor runs first, so CDI has not injected anything yet.
        log.append("[1] Constructor: bean instantiated, taxCalculator is ")
                .append(taxCalculator == null ? "null" : "set").append(".\n");
    }

    /**
     * Slide 17, step 3: an initializer method is a method annotated {@code @Inject}. CDI calls it after ALL the
     * injected fields have been filled, so the field is already set here, although nobody assigned it
     * in our code.
     */
    @Inject
    public void afterFieldsInjected() {
        log.append("[2] Field injection done, then initializer method (@Inject): taxCalculator is ")
                .append(taxCalculator == null ? "null" : "set").append(".\n");
    }

    /** Slide 17, step 4: runs last, when the bean is completely built. */
    @PostConstruct
    public void init() {
        log.append("[3] @PostConstruct: taxCalculator is ").append(taxCalculator == null ? "null" : "set")
                .append(" and safe to use (100 + tax = ").append(taxCalculator.withTax(100)).append(").\n");
    }

    public void runDemo() {
        // Resets and populates the log text shown in the XHTML page
        logText = log + "[4] Action method executed successfully.";
    }

    public String getLogText() {
        return logText;
    }

    public void setLogText(String logText) {
        this.logText = logText;
    }
}
