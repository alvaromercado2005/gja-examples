package cz.vutbr.fit.gja.l00.exercises;

/**
 * Contract shared by the exercise and its solution (L00-X01).
 *
 * <p>Having an interface lets ONE test class check both implementations:
 * the sample solution (always tested by the build) and the student's version.</p>
 */
public interface GreetingFormatter {

    /**
     * Builds a greeting.
     *
     * <ul>
     *   <li>{@code null} or blank name gives {@code "Hello, stranger!"}</li>
     *   <li>surrounding spaces are removed: {@code "  anna "} gives {@code "Hello, Anna!"}</li>
     *   <li>first letter upper case, the rest lower case: {@code "aNNA"} gives {@code "Hello, Anna!"}</li>
     * </ul>
     *
     * @param name the name typed by the user, may be {@code null}
     * @return the greeting, never {@code null}
     */
    String format(String name);
}
