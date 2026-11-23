package cz.vutbr.fit.gja.l04.validation;

import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseEvent;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.PhaseListener;

/**
 * <b>L04-E11 - PhaseListener observing validation short-circuiting</b>
 *
 * <p><b>Demonstrates:</b> when a converter or validator fails during Phase 3
 * ({@code Process Validations}), JSF sets {@code validationFailed = true} and calls
 * {@code FacesContext.renderResponse()}, skipping Phase 4 ({@code Update Model Values})
 * and Phase 5 ({@code Invoke Application}).</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides 47, 51, and 66.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Validation &amp; Skipped Phases, submit fewer
 * than 5 characters and watch the log jump straight from phase 3 to phase 6 without
 * calling the bean setter or action method. Then submit 5+ characters and see all 6 phases run.</p>
 *
 * <p><b>Pitfall:</b> when validation fails, your backing bean property keeps its previous
 * valid value because Phase 4 ({@code Update Model Values}) never executes — invalid user
 * input is never pushed into your domain model.</p>
 *
 * @see JsfValidationDemoBean
 * @see jakarta.faces.event.PhaseListener
 */
public class ValidationPhaseListener implements PhaseListener {

    private static final long serialVersionUID = 1L;

    @Override
    public PhaseId getPhaseId() {
        return PhaseId.ANY_PHASE;
    }

    @Override
    public void beforePhase(PhaseEvent event) {
        logPhase(event, "BEFORE");
    }

    @Override
    public void afterPhase(PhaseEvent event) {
        logPhase(event, "AFTER ");

        FacesContext ctx = event.getFacesContext();
        // Highlight the exact moment JSF short-circuits the lifecycle after validation errors.
        if (PhaseId.PROCESS_VALIDATIONS.equals(event.getPhaseId()) && ctx.isValidationFailed()) {
            JsfValidationDemoBean bean = findDemoBean(ctx);
            if (bean != null) {
                bean.appendEvent("      !! Validation failed -> JSF skips [4/6] UPDATE_MODEL_VALUES and [5/6] INVOKE_APPLICATION -> jumping to [6/6] RENDER_RESPONSE");
            }
        }
    }

    private void logPhase(PhaseEvent event, String boundary) {
        FacesContext ctx = event.getFacesContext();
        JsfValidationDemoBean bean = findDemoBean(ctx);
        if (bean != null) {
            PhaseId id = event.getPhaseId();
            bean.appendEvent(phaseTag(id) + " " + boundary + " " + id.getName());
        }
    }

    private JsfValidationDemoBean findDemoBean(FacesContext ctx) {
        return ctx.getApplication()
                .evaluateExpressionGet(ctx, "#{l04JsfValidationDemoBean}", JsfValidationDemoBean.class);
    }

    private String phaseTag(PhaseId id) {
        if (PhaseId.RESTORE_VIEW.equals(id)) return "[1/6]";
        if (PhaseId.APPLY_REQUEST_VALUES.equals(id)) return "[2/6]";
        if (PhaseId.PROCESS_VALIDATIONS.equals(id)) return "[3/6]";
        if (PhaseId.UPDATE_MODEL_VALUES.equals(id)) return "[4/6]";
        if (PhaseId.INVOKE_APPLICATION.equals(id)) return "[5/6]";
        if (PhaseId.RENDER_RESPONSE.equals(id)) return "[6/6]";
        return "[?/6]";
    }
}