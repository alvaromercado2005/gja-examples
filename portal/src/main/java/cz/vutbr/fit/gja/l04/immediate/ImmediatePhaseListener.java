package cz.vutbr.fit.gja.l04.immediate;

import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseEvent;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.PhaseListener;

/**
 * <b>L04-E12 - PhaseListener tracing immediate="true" execution</b>
 *
 * <p><b>Demonstrates:</b> setting {@code immediate="true"} on a {@code UICommand} button
 * queues its {@code ActionEvent} for the end of Phase 2 ({@code Apply Request Values})
 * instead of Phase 5 ({@code Invoke Application}). The default {@code ActionListener}
 * broadcasts the event there and calls {@code FacesContext.renderResponse()} when navigating
 * (or when invoked explicitly), jumping straight to Phase 6 ({@code Render Response}) and
 * skipping validation and model updates.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides 46, 51, and 57.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Immediate Attribute (Cancel Button), clear the
 * required text field so it is invalid, and click "Cancel (immediate=true)". Notice the
 * action executes in Phase 2 and jumps directly to Phase 6 without any validation error.</p>
 *
 * <p><b>Pitfall:</b> when an {@code immediate="true"} action returns {@code null} (staying on
 * the same view), the default {@code ActionListener} does not short-circuit automatically;
 * {@code FacesContext.getCurrentInstance().renderResponse()} must be called to skip Phase 3
 * ({@code Process Validations}) on non-immediate inputs.</p>
 *
 * @see JsfImmediateDemoBean
 * @see jakarta.faces.event.PhaseListener
 */
public class ImmediatePhaseListener implements PhaseListener {

    private static final long serialVersionUID = 1L;

    @Override
    public PhaseId getPhaseId() {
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
        JsfImmediateDemoBean bean = ctx.getApplication()
                .evaluateExpressionGet(ctx, "#{l04JsfImmediateDemoBean}", JsfImmediateDemoBean.class);

        if (bean != null) {
            PhaseId id = event.getPhaseId();
            bean.appendEvent(phaseTag(id) + " " + boundary + " " + id.getName());
        }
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