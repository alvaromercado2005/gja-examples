package cz.vutbr.fit.gja.l06.exercises;

import java.util.List;

/**
 * <b>L06-X03 - Exercise: entity states</b>
 * <p><b>Task:</b> predict EntityManager.contains() at each step of persist/detach/merge.</p>
 * <p><b>Check your solution:</b> remove @Disabled from
 * {@code src/test/java/cz/vutbr/fit/gja/person3/Person3ExerciseTest} and run mvn -pl portal test.</p>
 * <p><b>Sample solution:</b> exercises.solution.StateSolution</p>
 */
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
