package cz.vutbr.fit.gja.l06.mapping;

/** The same kind of object mapped by META-INF/orm.xml instead of annotations. */
public class XmlDocument {
    private Long id;
    private String label;
    private String body;

    protected XmlDocument() { }
    public XmlDocument(String label, String body) { this.label = label; this.body = body; }
    public Long getId() { return id; }
    public String getLabel() { return label; }
    public String getBody() { return body; }
}
