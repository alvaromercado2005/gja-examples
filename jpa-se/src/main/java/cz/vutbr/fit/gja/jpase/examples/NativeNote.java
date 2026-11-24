package cz.vutbr.fit.gja.jpase.examples;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Entity used by the native Hibernate bootstrap example. */
@Entity
@Table(name = "gja_native_note")
public class NativeNote {
    @Id @GeneratedValue
    private Long id;
    private String text;

    protected NativeNote() { }
    public NativeNote(String text) { this.text = text; }
    public Long getId() { return id; }
    public String getText() { return text; }
}
