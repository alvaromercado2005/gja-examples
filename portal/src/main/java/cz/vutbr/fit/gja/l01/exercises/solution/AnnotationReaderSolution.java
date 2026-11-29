package cz.vutbr.fit.gja.l01.exercises.solution;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import cz.vutbr.fit.gja.l01.exercises.AnnotationReader;

/**
 * <b>L01-X02 - Sample solution.</b>
 *
 * <p>Tested by {@code AnnotationReaderSolutionTest} on every build.</p>
 */
public class AnnotationReaderSolution implements AnnotationReader {

    /** The finished annotation. */
    // Step 1: PITFALL: without RUNTIME the annotation is dropped before the JVM loads the class (default: CLASS).
    @Retention(RetentionPolicy.RUNTIME)
    // Step 2: the compiler now rejects @Review on a method or a field.
    @Target(ElementType.TYPE)
    public @interface Review {

        String reviewer();

        // Step 3: with a default, users of the annotation may omit the member.
        int level() default 1;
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
        // Step 4: getAnnotation returns null (not an exception) when the annotation is missing.
        Review review = type.getAnnotation(Review.class);
        return review == null ? "nobody" : review.reviewer();
    }

    @Override
    public int levelOf(Class<?> type) {
        Review review = type.getAnnotation(Review.class);
        return review == null ? 0 : review.level();
    }
}
