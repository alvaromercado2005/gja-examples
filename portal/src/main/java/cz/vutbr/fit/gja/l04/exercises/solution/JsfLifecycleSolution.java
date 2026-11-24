package cz.vutbr.fit.gja.l04.exercises.solution;

import cz.vutbr.fit.gja.l04.exercises.JsfLifecycleQuiz;
import jakarta.faces.event.PhaseId;

import java.util.List;

/**
 * <b>L04-X02 - Sample Solution: JSF Lifecycle Phases and Short-Circuiting</b>
 *
 * <p>Reference implementation for {@link JsfLifecycleQuiz}.</p>
 */
public class JsfLifecycleSolution implements JsfLifecycleQuiz {

    @Override
    public List<PhaseId> fullPostbackOrder() {
        return List.of(
                PhaseId.RESTORE_VIEW,
                PhaseId.APPLY_REQUEST_VALUES,
                PhaseId.PROCESS_VALIDATIONS,
                PhaseId.UPDATE_MODEL_VALUES,
                PhaseId.INVOKE_APPLICATION,
                PhaseId.RENDER_RESPONSE
        );
    }

    @Override
    public List<PhaseId> validationFailureOrder() {
        return List.of(
                PhaseId.RESTORE_VIEW,
                PhaseId.APPLY_REQUEST_VALUES,
                PhaseId.PROCESS_VALIDATIONS,
                PhaseId.RENDER_RESPONSE
        );
    }

    @Override
    public List<PhaseId> immediateCancelOrder() {
        return List.of(
                PhaseId.RESTORE_VIEW,
                PhaseId.APPLY_REQUEST_VALUES,
                PhaseId.RENDER_RESPONSE
        );
    }
}