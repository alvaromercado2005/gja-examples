package cz.vutbr.fit.gja.l01.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * <b>Custom Annotation definition</b>
 *
 * <p><b>Demonstrates:</b> Defining a custom annotation with retention and target policies.</p>
 */
@Retention(RetentionPolicy.RUNTIME) // Available at runtime for reflection
@Target(ElementType.TYPE)           // Applicable to classes
public @interface Info {
    String author() default "Unknown";
    String description();
    int version() default 1;
}