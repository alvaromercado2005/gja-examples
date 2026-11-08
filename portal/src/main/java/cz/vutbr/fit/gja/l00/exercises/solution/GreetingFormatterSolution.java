package cz.vutbr.fit.gja.l00.exercises.solution;

import cz.vutbr.fit.gja.l00.exercises.GreetingFormatter;

import java.util.Locale;

/**
 * <b>L00-X01 - Sample solution.</b>
 *
 * <p>Tested by {@code GreetingFormatterSolutionTest} on every build, so the sample
 * solution can never silently break.</p>
 */
public class GreetingFormatterSolution implements GreetingFormatter {

    @Override
    public String format(String name) {
        // Step 1: isBlank() is true for "" and for whitespace only, so one check covers both.
        if (name == null || name.isBlank()) {
            return "Hello, stranger!";
        }

        // Step 2: strip() also removes Unicode spaces (trim() only removes chars <= ' ').
        // Locale.ROOT: toUpperCase() without a locale behaves differently on a Turkish computer ("i" -> "İ").
        String trimmed = name.strip();
        String normalised = trimmed.substring(0, 1).toUpperCase(Locale.ROOT)
                + trimmed.substring(1).toLowerCase(Locale.ROOT);

        // Step 3
        return "Hello, " + normalised + "!";
    }
}
