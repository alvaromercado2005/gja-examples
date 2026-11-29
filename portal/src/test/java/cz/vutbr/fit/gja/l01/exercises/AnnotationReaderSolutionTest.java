package cz.vutbr.fit.gja.l01.exercises;

import java.lang.annotation.Annotation;

import cz.vutbr.fit.gja.l01.exercises.solution.AnnotationReaderSolution;
import org.junit.jupiter.api.DisplayName;

/** Runs the L01-X02 tests against the sample solution. Always enabled: the build checks the solution. */
@DisplayName("L01-X02 sample solution")
class AnnotationReaderSolutionTest extends AbstractAnnotationReaderTest {

    @Override
    protected AnnotationReader create() {
        return new AnnotationReaderSolution();
    }

    @Override
    protected Class<? extends Annotation> annotationType() {
        return AnnotationReaderSolution.Review.class;
    }

    @Override
    protected Class<?> reviewedClass() {
        return AnnotationReaderSolution.ReviewedSample.class;
    }

    @Override
    protected Class<?> plainClass() {
        return AnnotationReaderSolution.PlainSample.class;
    }
}
