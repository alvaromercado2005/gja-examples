package cz.vutbr.fit.gja.l01.exercises;

/**
 * <b>L01-X02 - Exercise: write an annotation and read it with reflection</b>
 *
 * <p><b>Slides:</b> GJA 1 (Servlets and Java Server Pages), slides 30-38.</p>
 *
 * <p><b>Task:</b> complete the four TODOs: the meta-annotations {@code @Retention} and {@code @Target} and a
 * default value on the annotation {@link Review}, and the code that reads it with {@code getAnnotation}.
 * The rules are in {@link AnnotationReader}.</p>
 *
 * <p><b>Check your solution:</b> open {@code AnnotationReaderExerciseTest} (in src/test/java), remove its
 * {@code @Disabled} line and run {@code mvn -pl portal test}.</p>
 *
 * <p><b>Sample solution:</b> {@code exercises.solution.AnnotationReaderSolution}. Try first, look later!</p>
 */
public class AnnotationReaderExercise implements AnnotationReader {

    /** The annotation you complete in steps 1-3. */
    // TODO (L01-X02, step 1): keep the annotation at run time.
    // Hint: put @Retention here. The default is CLASS, and then getAnnotation() silently returns null.

    // TODO (L01-X02, step 2): allow the annotation on classes and interfaces only.
    // Hint: @Target takes ElementType constants; TYPE covers classes and interfaces.
    public @interface Review {

        String reviewer();

        // TODO (L01-X02, step 3): give this member the default value 1.
        // Hint: a member with a default can be left out when the annotation is used.
        int level();
    }

    /** A class that carries the annotation; the tests inspect it. */
    @Review(reviewer = "Anna", level = 3)
    public static class ReviewedSample {
    }

    /** A class without the annotation. */
    public static class PlainSample {
    }

    @Override
    public String reviewerOf(Class<?> type) {
        // TODO (L01-X02, step 4): read the annotation with type.getAnnotation(Review.class) and return its
        // reviewer, or "nobody" when getAnnotation returns null (the class has no @Review).
        return null;
    }

    @Override
    public int levelOf(Class<?> type) {
        // TODO (L01-X02, step 4, continued): the same with level(); return 0 when there is no annotation.
        return -1;
    }
}
