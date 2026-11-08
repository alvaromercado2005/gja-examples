package cz.vutbr.fit.gja.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot application with the examples of lecture 7.
 *
 * <p>{@code @SpringBootApplication} = {@code @Configuration} + {@code @EnableAutoConfiguration}
 * + {@code @ComponentScan} of this package and its sub-packages, so every example
 * must live under {@code cz.vutbr.fit.gja.spring}.</p>
 */
@SpringBootApplication
public class SpringExamplesApplication {

    /**
     * Starts the embedded server on port 8081 (see application.properties).
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(SpringExamplesApplication.class, args);
    }
}
