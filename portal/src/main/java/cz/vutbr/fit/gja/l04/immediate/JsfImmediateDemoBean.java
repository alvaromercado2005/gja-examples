package cz.vutbr.fit.gja.l04.immediate;

import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * <b>L04-E12 - JSF immediate="true" Cancel Button (demo backing bean)</b>
 *
 * <p>Compares a standard submit button (validated in Phase 3, executed in Phase 5)
 * against a Cancel button with {@code immediate="true"} (executed at the end of
 * Phase 2, short-circuiting straight to Phase 6).</p>
 *
 * @see ImmediatePhaseListener
 */
@Named("l04JsfImmediateDemoBean")
@ViewScoped
public class JsfImmediateDemoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private String projectTitle = "GJAe Portal v1";
    private String committedTitle = "GJAe Portal v1";
    private String statusMessage = "Edit the field or clear it, then compare Save vs. Cancel.";
    private final List<String> logLines = new ArrayList<>();

    public void appendEvent(String line) {
        if (line.startsWith("[1/6] BEFORE")) {
            logLines.clear();
            logLines.add("=== New request (isPostback="
                    + FacesContext.getCurrentInstance().isPostback() + ") ===");
        }
        logLines.add(line);
    }

    /**
     * Normal submit button (immediate=false): runs in Phase 5 ONLY if Phase 3 validation passes.
     */
    public String save() {
        this.committedTitle = this.projectTitle;
        this.statusMessage = "Saved valid title: \"" + committedTitle + "\"";
        logLines.add("      -> Normal save() executed in [5/6] INVOKE_APPLICATION");
        return null;
    }

    /**
     * Immediate Cancel button (immediate=true): the default ActionListener broadcasts its
     * ActionEvent at the end of Phase 2 (Apply Request Values) BEFORE non-immediate inputs are
     * validated, and renderResponse() skips the remaining phases to Phase 6.
     */
    public String cancel() {
        this.projectTitle = this.committedTitle;
        this.statusMessage = "Cancelled in Phase 2 — validation skipped, restored \"" + committedTitle + "\".";
        logLines.add("      -> Immediate cancel() executed at end of [2/6] APPLY_REQUEST_VALUES");
        logLines.add("      !! Calling FacesContext.renderResponse() -> skipping phases [3/6], [4/6], and [5/6]");

        // PITFALL: When returning null (staying on the same view), the default ActionListener
        // only skips Phase 3 (Process Validations) if FacesContext.renderResponse() is called.
        FacesContext.getCurrentInstance().renderResponse();
        return null;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
        logLines.add("      -> Setter setProjectTitle(\"" + projectTitle + "\") ran in [4/6] UPDATE_MODEL_VALUES");
    }

    public String getCommittedTitle() {
        return committedTitle;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public String getLogText() {
        return String.join("\n", logLines);
    }
}