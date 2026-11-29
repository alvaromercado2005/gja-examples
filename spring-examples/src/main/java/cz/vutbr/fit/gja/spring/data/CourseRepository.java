package cz.vutbr.fit.gja.spring.data;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * <b>L07-E03 - Spring Data JPA</b>
 *
 * <p><b>Demonstrates:</b> an interface that extends {@link JpaRepository} gets save, findById, findAll, delete...
 * without any implementation, and a <b>derived query method</b> such as {@code findByName} is turned into
 * JPQL from its name.</p>
 *
 * <p><b>Slides:</b> GJA 7 (Spring), Spring Data.</p>
 *
 * <p><b>Try it:</b> open <a href="http://localhost:8081/data">http://localhost:8081/data</a>, type a course name and
 * look at the table and at the {@code select ... where name=?} lines in the log of the Spring application.</p>
 *
 * <p><b>Pitfall:</b> the method name is the query: {@code findByNme} (a typo) makes the application fail at
 * startup with <i>No property 'nme' found</i>, not when the method is called.</p>
 */
public interface CourseRepository extends JpaRepository<Course, Long> {

    // Spring Data parses "findBy" + "Name": SELECT c FROM Course c WHERE c.name = ?1.
    // There is no class that implements this interface: Spring generates a proxy at startup.
    // Compare with lecture 6, where you wrote the same query with em.createQuery(...) by hand.
    List<Course> findByName(String name);
}
