package cz.vutbr.fit.gja.l02.cdi;

import java.io.Serializable;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

/**
 * <b>L02-E06 - CDI: injection order and scopes</b>
 *
 * <p><b>Demonstrates:</b> the exact lifecycle order of CDI beans:
 * constructor -> injected fields are assigned -> @PostConstruct method execution.</p>
 * <p><b>Slides:</b> GJA 2 (Testing, Maven and CDI), slides 51-60.</p>
 * <p><b>Try it:</b> open Lecture 2 > CDI Injection Order, press "Run CDI Demo"
 * and check the log to see the sequence of initialization.</p>
 * <p><b>Pitfall:</b> trying to use injected dependencies inside the constructor
 * will result in a NullPointerException because injection hasn't happened yet.</p>
 */
@Named("l02OrderBean")
@SessionScoped
public class OrderBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private StringBuilder log = new StringBuilder();
    private String logText = "Click 'Run CDI Demo' to start.";

    public OrderBean() {
        // The constructor runs first, before CDI performs dependency injection
        log.append("[1] Constructor: bean instantiated (injected fields are null here).\n");
    }

    @PostConstruct
    public void init() {
        // @PostConstruct runs immediately after dependency injection is complete
        log.append("[2] @PostConstruct: dependencies are now available and safe to use.\n");
    }

    public void runDemo() {
        // Resets and populates the log text shown in the XHTML page
        logText = log.toString() + "[3] Action method executed successfully.";
    }

    public String getLogText() {
        return logText;
    }

    public void setLogText(String logText) {
        this.logText = logText;
    }
}