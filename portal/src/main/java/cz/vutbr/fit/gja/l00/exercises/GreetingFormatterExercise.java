package cz.vutbr.fit.gja.l00.exercises;

/**
 * <b>L00-X01 - Exercise: your first fill-in exercise</b>
 *
 * <p><b>Task:</b> complete the three TODOs so that {@link #format(String)} follows the
 * rules described in {@link GreetingFormatter#format(String)}.</p>
 *
 * <p><b>Check your solution:</b> open {@code GreetingFormatterExerciseTest} (in src/test/java),
 * remove its {@code @Disabled} line and run {@code mvn -pl portal test}.
 * When all tests are green, you are done.</p>
 *
 * <p><b>Sample solution:</b> {@code exercises.solution.GreetingFormatterSolution}.
 * Try first, look later!</p>
 *
 * <p>This exercise is deliberately trivial: it shows the FORMAT every exercise of the
 * portal uses (TODO markers with an id and a step, a hint without the answer,
 * a test that tells you when you are right).</p>
 */
public class GreetingFormatterExercise implements GreetingFormatter {

    @Override
    public String format(String name) {
        // TODO (L00-X01, step 1): return the greeting for a stranger when the name is missing.
        // Hint: there are two "missing" cases - think about null AND about "   ".
        if (name == null || name.isBlank()) {
            return "Hello, stranger!";
        }

        // TODO (L00-X01, step 2): normalise the name - no surrounding spaces,
        // first letter upper case, the rest lower case.
        // Hint: String has methods for trimming, cutting and changing case.
        String trimmed = name.trim();
        String normalised = trimmed.substring(0, 1).toUpperCase() + trimmed.substring(1).toLowerCase();

        // TODO (L00-X01, step 3): build and return the final text "Hello, <name>!".
        return "Hello, " + normalised + "!";
    }
}