package cz.vutbr.fit.gja.l06.mapping;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

/** The annotation-based half of the simple mapping example. */
@Entity @Table(name = "gja_annotated_document")
public class AnnotatedDocument {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "label", nullable = false, length = 80)
    private String label;
    @Lob @Basic(fetch = FetchType.LAZY)
    private String body;
    @Transient
    private String uiHint = "not stored";

    protected AnnotatedDocument() { }
    public AnnotatedDocument(String label, String body) { this.label = label; this.body = body; }
    public Long getId() { return id; }
    public String getLabel() { return label; }
    public String getBody() { return body; }
    public String getUiHint() { return uiHint; }
}
