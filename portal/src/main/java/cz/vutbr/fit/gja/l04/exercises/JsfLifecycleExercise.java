package cz.vutbr.fit.gja.l04.exercises;

import jakarta.faces.event.PhaseId;

import java.util.List;

/**
 * <b>L04-X02 - Exercise: JSF Lifecycle Phases and Short-Circuiting</b>
 *
 * <p><b>Task:</b> complete the three {@code TODO} methods below using the standard
 * {@link PhaseId} constants ({@code RESTORE_VIEW}, {@code APPLY_REQUEST_VALUES},
 * {@code PROCESS_VALIDATIONS}, {@code UPDATE_MODEL_VALUES}, {@code INVOKE_APPLICATION},
 * {@code RENDER_RESPONSE}).</p>
 *
 * <p><b>Check your solution:</b> open {@code JsfLifecycleExerciseTest} (in
 * {@code src/test/java}), remove its {@code @Disabled} annotation, and run
 * {@code mvn -pl portal test}. When all tests are green, you are done.</p>
 *
 * <p><b>Sample solution:</b> {@code exercises.solution.JsfLifecycleSolution}.
 * Try first, look later!</p>
 *
 * @see JsfLifecycleQuiz
 * @see jakarta.faces.event.PhaseId
 */
public class JsfLifecycleExercise implements JsfLifecycleQuiz {

    @Override
    public List<PhaseId> fullPostbackOrder() {
        // TODO (L04-X02, step 1): return the 6 standard JSF phases in chronological order
        // for a normal postback without validation errors (see L04-E11).
        // Hint: starts with PhaseId.RESTORE_VIEW and ends with PhaseId.RENDER_RESPONSE.
        return List.of();
    }

    @Override
    public List<PhaseId> validationFailureOrder() {
        // TODO (L04-X02, step 2): return only the phases that execute when validation fails
        // in Phase 3 (see L04-E14).
        // Hint: JSF aborts before modifying the model or invoking the action, jumping to render.
        return List.of();
    }

    @Override
    public List<PhaseId> immediateCancelOrder() {
        // TODO (L04-X02, step 3): return the phases executed when a Cancel button with
        // immediate="true" triggers FacesContext.renderResponse() in Phase 2 (see L04-E12).
        // Hint: validation (Phase 3) is completely skipped.
        return List.of();
    }
}