package cz.vutbr.fit.gja.l01.exercises;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The tests of exercise L01-X02, written ONCE and run against both implementations.
 *
 * <p>Each variant has its own {@code Review} annotation, so the subclass supplies the annotation type and
 * the two sample classes.</p>
 */
abstract class AbstractAnnotationReaderTest {

    private AnnotationReader reader;

    /** @return the implementation to test */
    protected abstract AnnotationReader create();

    /** @return the {@code Review} annotation type of the implementation */
    protected abstract Class<? extends Annotation> annotationType();

    /** @return a class annotated with reviewer "Anna" and level 3 */
    protected abstract Class<?> reviewedClass();

    /** @return a class without the annotation */
    protected abstract Class<?> plainClass();

    @BeforeEach
    void setUp() {
        reader = create();
    }

    @Test
    @DisplayName("Step 1: @Retention(RUNTIME)")
    void retentionIsRuntime() {
        Retention retention = annotationType().getAnnotation(Retention.class);
        assertNotNull(retention, "Add @Retention to the annotation");
        assertEquals(RetentionPolicy.RUNTIME, retention.value());
    }

    @Test
    @DisplayName("Step 2: @Target(TYPE)")
    void targetIsType() {
        Target target = annotationType().getAnnotation(Target.class);
        assertNotNull(target, "Add @Target to the annotation");
        assertTrue(Arrays.asList(target.value()).contains(ElementType.TYPE));
    }

    @Test
    @DisplayName("Step 3: level has the default value 1")
    void levelHasDefault() throws Exception {
        Object defaultValue = annotationType().getMethod("level").getDefaultValue();
        assertEquals(1, defaultValue, "Give level() a default value");
    }

    @Test
    @DisplayName("Step 4: reads the reviewer and the level")
    void readsAnnotation() {
        assertEquals("Anna", reader.reviewerOf(reviewedClass()));
        assertEquals(3, reader.levelOf(reviewedClass()));
    }

    @Test
    @DisplayName("Step 4: a class without the annotation gives the fallback values")
    void missingAnnotation() {
        assertEquals("nobody", reader.reviewerOf(plainClass()));
        assertEquals(0, reader.levelOf(plainClass()));
    }
}
