package cz.vutbr.fit.gja.spring.data;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Fills the in-memory H2 database with a few courses when the application starts. */
@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedCourses(CourseRepository repository) {
        return args -> repository.saveAll(List.of(
                new Course("Java Web", 5),
                new Course("Databases", 6),
                new Course("Algorithms", 6)));
    }
}
