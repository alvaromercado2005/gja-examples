package cz.vutbr.fit.gja.l06.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/** An entity with an embedded composite key. */
@Entity
@Table(name = "gja_enrollment")
public class Enrollment {
    @EmbeddedId
    private EnrollmentId id;
    private String status;

    protected Enrollment() { }
    public Enrollment(EnrollmentId id, String status) {
        this.id = id;
        this.status = status;
    }
    public EnrollmentId getId() { return id; }
    public String getStatus() { return status; }
}
