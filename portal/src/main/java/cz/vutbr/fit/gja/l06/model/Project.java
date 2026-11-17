package cz.vutbr.fit.gja.l06.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * Shared project entity for the many-to-many example.
 *
 * <p><b>Demonstrates:</b> the inverse side of an employee-project association.</p>
 * <p><b>Slides:</b> GJAe lecture 6, entity relationships.</p>
 * <p><b>Try it:</b> inspect the relationship demo and its join-table SQL.</p>
 * <p><b>Pitfall:</b> mappedBy names the owning Java property, not a SQL column.</p>
 */
@Entity
@Table(name = "gja_project")
public class Project implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToMany(mappedBy = "projects")
    private Set<Employee> employees = new HashSet<>();

    protected Project() {
    }

    public Project(String title) {
        this.title = title;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public Set<Employee> getEmployees() { return employees; }
}
