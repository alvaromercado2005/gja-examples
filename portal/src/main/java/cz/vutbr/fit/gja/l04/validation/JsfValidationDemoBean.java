package cz.vutbr.fit.gja.l04.validation;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.ValidatorException;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * <b>L04-E11 - JSF Validation &amp; Skipped Phases (demo backing bean)</b>
 *
 * <p>Combines a declarative {@code <f:validateLength>} rule with a custom validator method
 * ({@link #validateNoSpaces}) to demonstrate how validation failures prevent Phase 4
 * (model update) and Phase 5 (action invocation) from running.</p>
 *
 * @see ValidationPhaseListener
 */
@Named("l04JsfValidationDemoBean")
@ViewScoped
public class JsfValidationDemoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private String courseCode = "GJA2026";
    private String savedCourseCode = "GJA2026";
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
     * Custom validator method bound via {@code validator="#{l04JsfValidationDemoBean.validateNoSpaces}"}.
     * Runs during Phase 3 (Process Validations) after standard validators.
     */
    public void validateNoSpaces(FacesContext context, UIComponent component, Object value) {
        if (value != null && value.toString().contains(" ")) {
            // PITFALL: Throwing ValidatorException marks the UIInput invalid and queues a
            // FacesMessage; JSF will automatically bypass Update Model Values and Invoke Application.
            throw new ValidatorException(new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Spaces are not allowed in the course code.",
                    null));
        }
    }

    public String getCourseCode() {
        return courseCode;
    }

    /** Executed ONLY if Phase 3 (Process Validations) succeeds. */
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
        logLines.add("      -> Setter setCourseCode(\"" + courseCode + "\") ran in [4/6] UPDATE_MODEL_VALUES");
    }

    /** Executed ONLY if Phase 3 and Phase 4 succeed. */
    public String save() {
        this.savedCourseCode = courseCode;
        logLines.add("      -> Action save() ran in [5/6] INVOKE_APPLICATION");
        return null;
    }

    public String getSavedCourseCode() {
        return savedCourseCode;
    }

    public String getLogText() {
        return String.join("\n", logLines);
    }
}