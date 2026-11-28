package cz.vutbr.fit.gja.l00.hello;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * <b>L00-E01 - Anatomy of an example</b>
 *
 * <p><b>Demonstrates:</b> how every example of this portal is built: a small backing bean,
 * a page that uses the shared template, and a live log that makes invisible things
 * (here, when the bean is created) visible. Use this class as the model for your own
 * examples: header Javadoc, comments that explain <i>why</i>, and a {@code PITFALL}.</p>
 *
 * <p><b>Slides:</b> none (introduction to the portal).</p>
 *
 * <p><b>Try it:</b> open Lecture 0 &gt; Anatomy of an example, type a name and press
 * "Greet" several times. The log shows that {@code @PostConstruct} ran only ONCE:
 * the same bean instance serves every click while you stay on the page.
 * Reload the page (F5) and a new instance is created.</p>
 *
 * <p><b>Pitfall:</b> a {@code @ViewScoped} bean is stored in the session between requests,
 * so it must implement {@link Serializable}; otherwise the server may fail when it
 * passivates the session.</p>
 *
 * @see jakarta.faces.view.ViewScoped
 */
// PITFALL: a bare @Named would be called "helloBean" - any other HelloBean in the WAR gets the
// same name and the deployment fails (ambiguous name). Always prefix it with the lecture.
@Named("l00HelloBean") // makes the bean reachable from the page as #{l00HelloBean}
@ViewScoped     // one instance per page view: lives across Ajax requests on the same page
public class HelloBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");

    /** Bound to the input field with value="#{l00HelloBean.name}". */
    private String name;

    /** Last greeting, shown on the page. */
    private String greeting;

    /** Everything that happens to this bean, so the student can SEE the lifecycle. */
    private final List<String> log = new ArrayList<>();

    /** Counts the clicks served by THIS instance (it would always be 1 with @RequestScoped). */
    private int clicks;

    /**
     * Runs once, after CDI has created the bean and injected its dependencies.
     * Use it instead of the constructor for initialisation that needs injected fields.
     */
    @PostConstruct
    void init() {
        log("@PostConstruct: new HelloBean instance " + Integer.toHexString(System.identityHashCode(this)));
    }

    /**
     * Action of the "Greet" button. Called in the Invoke Application phase,
     * AFTER the value of the input field has already been copied into {@link #name}.
     */
    public void greet() {
        clicks++;
        // Blank input is allowed on purpose: the example is about scopes, not validation (see lecture 4).
        String who = (name == null || name.isBlank()) ? "stranger" : name.trim();
        greeting = "Hello, " + who + "!";
        log("greet() #" + clicks + " on the same instance -> \"" + greeting + "\"");
    }

    private void log(String message) {
        log.add(LocalTime.now().format(TIME) + "  " + message);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGreeting() { return greeting; }
    public int getClicks() { return clicks; }

    /** @return the log as one text block for the &lt;pre&gt; on the page */
    public String getLogText() {
        return String.join("\n", log);
    }
}
