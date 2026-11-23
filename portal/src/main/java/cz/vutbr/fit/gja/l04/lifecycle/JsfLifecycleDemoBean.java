package cz.vutbr.fit.gja.l04.lifecycle;

import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * <b>L04-E10 - Jakarta Faces Lifecycle (demo backing bean)</b>
 *
 * <p>Collects phase events emitted by {@link LifecycleTrackerListener} and logs
 * when bean property setters ({@code Update Model Values}) and action methods
 * ({@code Invoke Application}) run relative to the 6 lifecycle phases.</p>
 *
 * @see LifecycleTrackerListener
 */
@Named("l04JsfLifecycleDemoBean")
@ViewScoped
public class JsfLifecycleDemoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private String inputText = "Hello Jakarta Faces";
    private String lastSubmittedValue = "(none yet)";
    private final List<String> phaseLog = new ArrayList<>();
    private int requestCount = 0;

    /** Called by LifecycleTrackerListener on every phase boundary. */
    public void appendPhaseEvent(String entry) {
        // Start a visual separator whenever a new postback begins at RESTORE_VIEW.
        if (entry.startsWith("[1/6] BEFORE")) {
            requestCount++;
            phaseLog.clear();
            phaseLog.add("=== Postback #" + requestCount + " (isPostback="
                    + FacesContext.getCurrentInstance().isPostback() + ") ===");
        }
        phaseLog.add(entry);
    }

    /** Setter invoked by JSF during Phase 4 (Update Model Values). */
    public void setInputText(String inputText) {
        this.inputText = inputText;
        phaseLog.add("      -> Bean setter setInputText(\"" + inputText
                + "\") executed inside Update Model Values");
    }

    public String getInputText() {
        return inputText;
    }

    /** Action method invoked by JSF during Phase 5 (Invoke Application). */
    public String submit() {
        this.lastSubmittedValue = inputText;
        phaseLog.add("      -> Action method submit() executed inside Invoke Application");
        // PITFALL: Returning null (or void) keeps the user on the same view and proceeds
        // to Phase 6 (Render Response) without creating a new @ViewScoped bean.
        return null;
    }

    public String getLastSubmittedValue() {
        return lastSubmittedValue;
    }

    public String getPhaseLogText() {
        return String.join("\n", phaseLog);
    }
}