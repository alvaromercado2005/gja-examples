package cz.vutbr.fit.gja.jpase.examples;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** A small entity used to demonstrate application-managed JPA transactions. */
@Entity
@Table(name = "gja_jpa_note")
public class JpaNote {
    @Id @GeneratedValue
    private Long id;
    private String text;

    protected JpaNote() { }
    public JpaNote(String text) { this.text = text; }
    public Long getId() { return id; }
    public String getText() { return text; }
}
