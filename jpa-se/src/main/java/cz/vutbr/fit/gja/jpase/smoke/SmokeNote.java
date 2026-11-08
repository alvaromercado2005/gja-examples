package cz.vutbr.fit.gja.jpase.smoke;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/**
 * Minimal entity used only by {@link SmokeCheck} to prove the module is set up correctly.
 * Person 3 can delete this package once the real lecture 6 examples exist.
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
