package cz.vutbr.fit.gja.l06.web;

import cz.vutbr.fit.gja.l06.model.Customer;
import cz.vutbr.fit.gja.l06.model.Employee;
import cz.vutbr.fit.gja.l06.model.Enrollment;
import cz.vutbr.fit.gja.l06.model.EnrollmentId;
import cz.vutbr.fit.gja.l06.model.Project;
import cz.vutbr.fit.gja.l06.model.Registration;
import cz.vutbr.fit.gja.l06.model.RegistrationId;
import cz.vutbr.fit.gja.l06.model.Sale;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * <b>L06-E01, E03, E04, E05, E07, E10, E12, E13 - JPA lab</b>
 *
 * <p><b>Demonstrates:</b> small, independent live demonstrations of the JPA concepts of
 * lecture 6 (keys, persistence context, EntityManager operations, queries, relationships,
 * entity states, Criteria API and native SQL). Each public action runs in one transaction
 * and writes its observations to the page.</p>
 *
 * <p><b>Slides:</b> GJA 7 (L06), slides 4-6, 10-20, 25-27, 50-54 and 63-67;
 * see catalog/l06.json for the range of each example.</p>
 *
 * <p><b>Try it:</b> Lecture 6 &gt; any of the examples above, press "Run" and read the log;
 * the generated SQL is in the WildFly log ({@code hibernate.show_sql}); E03 also
 * shows the statement count on its page.</p>
 *
 * <p><b>Pitfall:</b> see the {@code // PITFALL:} comment in each method - every action shows
 * one classic exam trap.</p>
 *
 * @see jakarta.persistence.EntityManager
 */
@Named("l06JpaLab")
@RequestScoped
@Transactional
public class JpaLabBean {
    @PersistenceContext(unitName = "gja")
    private EntityManager em;

    private String result = "Press Run to see the result.";

    private static String unique(String prefix) {
        return prefix + "-" + UUID.randomUUID().toString().substring(0, 8);
    }

    /** L06-E01: a simple generated key, @EmbeddedId and record @IdClass. */
    public void identity() {
        // PITFALL: a composite key class (EnrollmentId) needs equals()/hashCode() based on all
        // key fields, otherwise find() by key and the persistence context cannot match it.
        Customer customer = new Customer(unique("Customer"));
        em.persist(customer);
        EnrollmentId key = new EnrollmentId(customer.getId(), 6L);
        Enrollment enrollment = new Enrollment(key, "active");
        em.persist(enrollment);
        RegistrationId recordKey = new RegistrationId(customer.getId(), 7L);
        em.persist(new Registration(recordKey.studentId(), recordKey.workshopId(), "registered"));
        em.flush();
        result = "@Id generated customer id: " + customer.getId()
                + "\n@EmbeddedId enrollment key: (" + key.getStudentId() + ", " + key.getCourseId() + ")"
                + "\nFound by composite key: " + em.find(Enrollment.class, key).getStatus();
        result += "\n@IdClass record key: (" + recordKey.studentId() + ", " + recordKey.workshopId() + ")"
                + "\nFound by record key: " + em.find(Registration.class, recordKey).getStatus();
    }

    /** L06-E03: two finds inside one persistence context have Java identity. */
    public void context() {
        // PITFALL: first == second only holds inside ONE persistence context; after clear()
        // or in another transaction find() returns a different Java object.
        Customer original = new Customer(unique("Context"));
        em.persist(original);
        em.flush();
        Long id = original.getId();
        em.clear(); // Force the first find to load from the database.
        Statistics stats = em.getEntityManagerFactory().unwrap(SessionFactory.class).getStatistics();
        stats.setStatisticsEnabled(true);
        long statementsBeforeFind = stats.getPrepareStatementCount();
        Customer first = em.find(Customer.class, id);
        Customer second = em.find(Customer.class, id);
        long findStatements = stats.getPrepareStatementCount() - statementsBeforeFind;
        boolean same = first == second;
        boolean beforeDetach = em.contains(first);
        em.detach(first);
        result = "Two find() calls return the same object: " + same
                + "\ncontains() before detach: " + beforeDetach
                + "\ncontains() after detach: " + em.contains(first)
                + "\nSQL statements for two find() calls: " + findStatements;
    }

    /** L06-E04: persist, find, detach, merge, refresh and remove. */
    public void operations() {
        // PITFALL: merge() does NOT attach its argument - keep working with the returned
        // instance; later changes to "found" would be ignored.
        Customer customer = new Customer(unique("Operations"));
        em.persist(customer);
        em.flush();
        Long id = customer.getId();
        Customer found = em.find(Customer.class, id);
        em.detach(found);
        found.setName("changed while detached");
        Customer managed = em.merge(found);
        boolean different = managed != found;
        em.flush();
        managed.setName("unflushed change");
        em.refresh(managed); // Reload the database value, discarding the unflushed change.
        String refreshed = managed.getName();
        em.remove(managed);
        em.flush();
        result = "persist() id: " + id + "\nfind() returned object: " + (found != null)
                + "\nmerge() returned a different managed instance: " + different
                + "\nrefresh() restored: " + refreshed
                + "\nfind() after remove(): " + em.find(Customer.class, id);
    }

    /** L06-E05: named, dynamic and native queries, pagination and a bulk update. */
    public void queries() {
        // PITFALL: a bulk update goes straight to the database and bypasses the persistence
        // context, so already-managed instances keep stale values until clear() or refresh().
        String name = unique("Query");
        em.persist(new Customer(name));
        em.flush();
        List<Customer> dynamic = em.createQuery("select c from Customer c where c.name = :name", Customer.class)
                .setParameter("name", name).setMaxResults(1).getResultList();
        List<Customer> named = em.createNamedQuery("Customer.byName", Customer.class)
                .setParameter("name", name).getResultList();
        Object nativeCount = em.createNativeQuery("select count(*) from gja_customer").getSingleResult();
        int updated = em.createQuery("update Customer c set c.name = :newName where c.name = :oldName")
                .setParameter("newName", name + "-updated").setParameter("oldName", name).executeUpdate();
        em.clear(); // Bulk updates bypass already-managed entity instances.
        result = "Dynamic query rows: " + dynamic.size() + "\nNamed query rows: " + named.size()
                + "\nNative SQL total rows: " + nativeCount + "\nBulk update rows: " + updated;
    }

    /** L06-E07: maintain both Java sides while only the owning side writes each FK. */
    public void relationships() {
        // PITFALL: only the owning side (the one without mappedBy) is written to the database;
        // setting only Customer.sales would save no foreign key. Helper methods keep both sides.
        Customer customer = new Customer(unique("Buyer"));
        Sale sale = new Sale(new BigDecimal("24.50"));
        customer.addSale(sale);
        em.persist(customer);
        em.persist(sale);
        Employee employee = new Employee(unique("Employee"));
        Project project = new Project(unique("Project"));
        employee.addProject(project);
        em.persist(project);
        em.persist(employee);
        em.flush();
        result = "Sale " + sale.getId() + " belongs to customer " + sale.getCustomer().getId()
                + "\nCustomer.sales contains sale: " + customer.getSales().contains(sale)
                + "\nEmployee.projects contains project: " + employee.getProjects().contains(project)
                + "\nProject.employees contains employee: " + project.getEmployees().contains(employee);
    }

    /** L06-E10: the EntityManager reports whether an instance is currently managed. */
    public void states() {
        // PITFALL: after merge() the original object is still detached (contains() is false);
        // only the copy returned by merge() is managed.
        Customer customer = new Customer(unique("State"));
        boolean transientState = em.contains(customer);
        em.persist(customer);
        boolean persistentState = em.contains(customer);
        em.flush();
        em.detach(customer);
        boolean detachedState = em.contains(customer);
        Customer merged = em.merge(customer);
        result = "Transient contains(): " + transientState
                + "\nPersistent contains(): " + persistentState
                + "\nDetached contains(): " + detachedState
                + "\nmerge() returns a managed copy: " + (em.contains(merged) && merged != customer);
    }

    /** L06-E12: a type-safe criteria query with a filter and sort order. */
    public void criteria() {
        // PITFALL: root.get("name") is checked only at runtime - a typo fails when the query
        // runs. The static metamodel (Customer_.name) catches it at compile time.
        String prefix = unique("Criteria");
        em.persist(new Customer(prefix + "-A"));
        em.persist(new Customer(prefix + "-B"));
        em.flush();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<String> query = cb.createQuery(String.class);
        Root<Customer> root = query.from(Customer.class);
        query.select(root.get("name"))
                .where(cb.like(root.get("name"), prefix + "%"))
                .orderBy(cb.desc(root.get("name")));
        result = "CriteriaBuilder result (descending): " + em.createQuery(query).getResultList();
    }

    /** L06-E13: a parameterized native SQL query that returns entity instances. */
    public void nativeSql() {
        // PITFALL: never concatenate user input into native SQL (SQL injection); bind it as a
        // parameter like ?1, as done here.
        String name = unique("Native");
        em.persist(new Customer(name));
        em.flush();
        @SuppressWarnings("unchecked")
        List<Customer> found = em.createNativeQuery("select * from gja_customer where name = ?1", Customer.class)
                .setParameter(1, name).getResultList();
        result = "Native SQL returned " + found.size() + " Customer entity; name=" + found.getFirst().getName();
    }

    public String getResult() { return result; }
}
