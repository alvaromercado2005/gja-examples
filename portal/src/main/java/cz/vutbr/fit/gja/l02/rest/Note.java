package cz.vutbr.fit.gja.l02.rest;

/** JSON representation of a note; JSON-B needs a no-argument constructor. */
public class Note {
    private Long id;
    private String text;

    public Note() {
    }

    public Note(Long id, String text) {
        this.id = id;
        this.text = text;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
}
