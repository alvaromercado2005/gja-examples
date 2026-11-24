package cz.vutbr.fit.gja.jpase.examples;

/** Plain Java object mapped through a legacy Hibernate hbm.xml file. */
public class NativeXmlNote {
    private Long id;
    private String text;
    protected NativeXmlNote() { }
    public NativeXmlNote(String text) { this.text = text; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
}
