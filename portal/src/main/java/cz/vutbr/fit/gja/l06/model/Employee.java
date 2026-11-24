package cz.vutbr.fit.gja.l06.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * Shared employee entity for the many-to-many example.
 *
 * <p><b>Demonstrates:</b> the owning side of a join table.</p>
 * <p><b>Slides:</b> GJAe lecture 6, entity relationships.</p>
 * <p><b>Try it:</b> add a project and inspect gja_employee_project.</p>
 * <p><b>Pitfall:</b> only modifying the inverse Project.employees set is insufficient.</p>
 */
@Entity
@Table(name = "gja_employee")
public class Employee implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToMany
    @JoinTable(name = "gja_employee_project",
            joinColumns = @JoinColumn(name = "employee_id"),
            inverseJoinColumns = @JoinColumn(name = "project_id"))
    private Set<Project> projects = new HashSet<>();

    protected Employee() {
    }

    public Employee(String name) {
        this.name = name;
    }

    public void addProject(Project project) {
        projects.add(project);
        project.getEmployees().add(this);
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Set<Project> getProjects() { return projects; }
}
