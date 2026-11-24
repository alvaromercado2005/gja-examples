package cz.vutbr.fit.gja.l06.interceptor;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Entity used only by the interceptor life-cycle demo. */
@Entity @Table(name = "gja_intercepted_note")
public class InterceptedNote {
    @Id @GeneratedValue
    private Long id;
    private String text;
    protected InterceptedNote() { }
    public InterceptedNote(String text) { this.text = text; }
    public Long getId() { return id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
}
