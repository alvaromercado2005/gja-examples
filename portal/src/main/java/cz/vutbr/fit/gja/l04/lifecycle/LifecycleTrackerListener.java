package cz.vutbr.fit.gja.l04.lifecycle;

import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseEvent;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.PhaseListener;

/**
 * <b>L04-E10 - Jakarta Faces Lifecycle PhaseListener</b>
 *
 * <p><b>Demonstrates:</b> how a {@link PhaseListener} intercepts {@code beforePhase}
 * and {@code afterPhase} across all six phases of the Jakarta Faces request processing
 * lifecycle (Restore View, Apply Request Values, Process Validations, Update Model
 * Values, Invoke Application, and Render Response).</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides 44-51.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Jakarta Faces Lifecycle, type a message and
 * press "Submit postback". Notice all 6 phases execute in strict order, with your
 * setter running during phase 4 and your action method running during phase 5.</p>
 *
 * <p><b>Pitfall:</b> on an initial HTTP GET request (non-postback), JSF skips phases
 * 2 through 5 and jumps directly from Restore View to Render Response because there
 * is no submitted form data to decode, validate, or apply to the model.</p>
 *
 * @see JsfLifecycleDemoBean
 * @see jakarta.faces.event.PhaseListener
 */
public class LifecycleTrackerListener implements PhaseListener {

    private static final long serialVersionUID = 1L;

    @Override
    public PhaseId getPhaseId() {
        // Listen to all 6 phases of the JSF lifecycle rather than a single phase.
        return PhaseId.ANY_PHASE;
    }

    @Override
    public void beforePhase(PhaseEvent event) {
        record(event, "BEFORE");
    }

    @Override
    public void afterPhase(PhaseEvent event) {
        record(event, "AFTER ");
    }

    private void record(PhaseEvent event, String boundary) {
        FacesContext ctx = event.getFacesContext();
        JsfLifecycleDemoBean demoBean = ctx.getApplication()
                .evaluateExpressionGet(ctx, "#{l04JsfLifecycleDemoBean}", JsfLifecycleDemoBean.class);

        if (demoBean != null) {
            PhaseId id = event.getPhaseId();
            demoBean.appendPhaseEvent(formatPhaseNumber(id) + " " + boundary + " " + id.getName());
        }
    }

    private String formatPhaseNumber(PhaseId id) {
        if (PhaseId.RESTORE_VIEW.equals(id)) return "[1/6]";
        if (PhaseId.APPLY_REQUEST_VALUES.equals(id)) return "[2/6]";
        if (PhaseId.PROCESS_VALIDATIONS.equals(id)) return "[3/6]";
        if (PhaseId.UPDATE_MODEL_VALUES.equals(id)) return "[4/6]";
        if (PhaseId.INVOKE_APPLICATION.equals(id)) return "[5/6]";
        if (PhaseId.RENDER_RESPONSE.equals(id)) return "[6/6]";
        return "[?/6]";
    }
}