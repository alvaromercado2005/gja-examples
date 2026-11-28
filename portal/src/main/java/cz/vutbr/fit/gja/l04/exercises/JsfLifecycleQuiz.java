package cz.vutbr.fit.gja.l04.exercises;

import jakarta.faces.event.PhaseId;

import java.util.List;

/**
 * <b>L04-X02 - Contract for the JSF Request Processing Lifecycle Exercise</b>
 *
 * <p><b>Demonstrates:</b> the six standard Jakarta Faces lifecycle phases
 * ({@link PhaseId}) and how short-circuiting via {@code FacesContext.renderResponse()}
 * alters which phases execute on validation failure or {@code immediate="true"} actions.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides 45–48, 51, and 57.</p>
 *
 * <p><b>Pitfall:</b> when conversion or validation fails in {@code PROCESS_VALIDATIONS},
 * JSF never updates backing bean properties ({@code UPDATE_MODEL_VALUES}) and never calls
 * the action method ({@code INVOKE_APPLICATION}); it jumps straight to {@code RENDER_RESPONSE}.</p>
 */
public interface JsfLifecycleQuiz {

    /**
     * Returns all 6 JSF lifecycle phases in exact execution order for a valid postback.
     */
    List<PhaseId> fullPostbackOrder();

    /**
     * Returns the phases executed when a validator fails during {@code PROCESS_VALIDATIONS}.
     */
    List<PhaseId> validationFailureOrder();

    /**
     * Returns the phases executed when an {@code immediate="true"} command button invokes
     * {@code FacesContext.renderResponse()} during {@code APPLY_REQUEST_VALUES}.
     */
    List<PhaseId> immediateCancelOrder();
}