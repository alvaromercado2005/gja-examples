package cz.vutbr.fit.gja.l06.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

/** A composite identity stored directly in the entity's @Id fields. */
@Entity
@Table(name = "gja_registration")
@IdClass(RegistrationId.class)
public class Registration {
    @Id private Long studentId;
    @Id private Long workshopId;
    private String status;

    protected Registration() { }
    public Registration(Long studentId, Long workshopId, String status) {
        this.studentId = studentId;
        this.workshopId = workshopId;
        this.status = status;
    }
    public String getStatus() { return status; }
}
