package cz.vutbr.fit.gja.l06.exercises;

import java.util.List;

/** L06-X03: predict EntityManager.contains() at each step of persist/detach/merge. */
public final class StateExercise {
    private StateExercise() { }

    /**
     * Return the five contains() answers for: new object; after persist;
     * after detach; original after merge; returned copy after merge.
     */
    public static List<Boolean> predictions() {
        // TODO (L06-X03, step 1): trace which object is managed after each call.
        // Hint: merge returns a managed copy; it does not attach the argument.
        return List.of();
    }
}
