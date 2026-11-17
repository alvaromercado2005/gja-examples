package cz.vutbr.fit.gja.l06.model;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

/** Value object for a two-column primary key. */
@Embeddable
public class EnrollmentId implements Serializable {
    private Long studentId;
    private Long courseId;

    protected EnrollmentId() { }
    public EnrollmentId(Long studentId, Long courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }
    public Long getStudentId() { return studentId; }
    public Long getCourseId() { return courseId; }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof EnrollmentId id)) return false;
        return Objects.equals(studentId, id.studentId) && Objects.equals(courseId, id.courseId);
    }
    @Override public int hashCode() { return Objects.hash(studentId, courseId); }
}
