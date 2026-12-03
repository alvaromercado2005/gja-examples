package cz.vutbr.fit.gja.jpase.smoke;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/**
 * Minimal entity used by {@link SmokeCheck} to verify JPA persistence in Java SE.
 */
@Entity
public class SmokeNote {

    @Id
    @GeneratedValue
    private Long id;

    private String text;

    /** JPA needs a no-argument constructor (it may be protected). */
    protected SmokeNote() {
    }

    public SmokeNote(String text) {
        this.text = text;
    }

    public Long getId() { return id; }
    public String getText() { return text; }
}
