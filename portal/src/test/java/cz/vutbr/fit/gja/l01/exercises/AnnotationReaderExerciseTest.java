package cz.vutbr.fit.gja.l01.exercises;

import java.lang.annotation.Annotation;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;

/**
 * Runs the L01-X02 tests against YOUR version of the exercise.
 *
 * <p>STUDENT: remove the {@code @Disabled} line below, then run {@code mvn -pl portal test}.</p>
 */
@Disabled("Remove this line when you have completed exercise L01-X02")
@DisplayName("L01-X02 your solution")
class AnnotationReaderExerciseTest extends AbstractAnnotationReaderTest {

    @Override
    protected AnnotationReader create() {
        return new AnnotationReaderExercise();
    }

    @Override
    protected Class<? extends Annotation> annotationType() {
        return AnnotationReaderExercise.Review.class;
    }

    @Override
    protected Class<?> reviewedClass() {
        return AnnotationReaderExercise.ReviewedSample.class;
    }

    @Override
    protected Class<?> plainClass() {
        return AnnotationReaderExercise.PlainSample.class;
    }
}
