package cz.vutbr.fit.gja.l04.exercises;

import jakarta.faces.event.PhaseId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Shared JUnit 5 verification suite for exercise L04-X02.
 * Executed against both the sample solution (enabled) and the student exercise (once enabled).
 */
abstract class AbstractJsfLifecycleTest {

    private JsfLifecycleQuiz quiz;

    protected abstract JsfLifecycleQuiz createQuiz();

    @BeforeEach
    void setUp() {
        quiz = createQuiz();
    }

    @Test
    @DisplayName("Step 1: full postback executes all 6 phases in order")
    void fullPostbackOrder() {
        List<PhaseId> expected = List.of(
                PhaseId.RESTORE_VIEW,
                PhaseId.APPLY_REQUEST_VALUES,
                PhaseId.PROCESS_VALIDATIONS,
                PhaseId.UPDATE_MODEL_VALUES,
                PhaseId.INVOKE_APPLICATION,
                PhaseId.RENDER_RESPONSE
        );
        assertEquals(expected, quiz.fullPostbackOrder());
    }

    @Test
    @DisplayName("Step 2: validation failure skips UPDATE_MODEL_VALUES and INVOKE_APPLICATION")
    void validationFailureOrder() {
        List<PhaseId> expected = List.of(
                PhaseId.RESTORE_VIEW,
                PhaseId.APPLY_REQUEST_VALUES,
                PhaseId.PROCESS_VALIDATIONS,
                PhaseId.RENDER_RESPONSE
        );
        assertEquals(expected, quiz.validationFailureOrder());
    }

    @Test
    @DisplayName("Step 3: immediate=\"true\" cancel skips PROCESS_VALIDATIONS as well")
    void immediateCancelOrder() {
        List<PhaseId> expected = List.of(
                PhaseId.RESTORE_VIEW,
                PhaseId.APPLY_REQUEST_VALUES,
                PhaseId.RENDER_RESPONSE
        );
        assertEquals(expected, quiz.immediateCancelOrder());
    }
}