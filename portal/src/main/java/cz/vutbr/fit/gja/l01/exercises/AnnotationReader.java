package cz.vutbr.fit.gja.l01.exercises;

/**
 * Contract shared by the exercise and its solution (L01-X02).
 *
 * <p>The annotation {@code @Review} has two members, {@code reviewer} (a {@code String}) and {@code level}
 * (an {@code int}), and it is written by the student. It must satisfy these rules:</p>
 * <ul>
 *   <li>it is kept at run time, otherwise reflection cannot see it (slide 30);</li>
 *   <li>it can be put on a class or interface only (slide 38);</li>
 *   <li>{@code level} has the default value {@code 1} (slide 32).</li>
 * </ul>
 *
 * <p>The reader looks at a class with reflection:</p>
 * <ul>
 *   <li>{@link #reviewerOf(Class)} returns the {@code reviewer} of the annotation, or {@code "nobody"}
 *       when the class has no {@code @Review};</li>
 *   <li>{@link #levelOf(Class)} returns the {@code level}, or {@code 0} when the class has no {@code @Review}.</li>
 * </ul>
 */
public interface AnnotationReader {

    /**
     * @param type the class to inspect
     * @return the reviewer named in {@code @Review}, or {@code "nobody"}
     */
    String reviewerOf(Class<?> type);

    /**
     * @param type the class to inspect
     * @return the level named in {@code @Review}, or {@code 0}
     */
    int levelOf(Class<?> type);
}
