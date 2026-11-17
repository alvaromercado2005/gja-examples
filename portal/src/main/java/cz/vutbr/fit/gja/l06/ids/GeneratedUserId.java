package cz.vutbr.fit.gja.l06.ids;

import org.hibernate.annotations.IdGeneratorType;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/** Modern Hibernate identifier-generator annotation. */
@IdGeneratorType(UserIdGenerator.class)
@Retention(RUNTIME)
@Target(FIELD)
public @interface GeneratedUserId {
}
