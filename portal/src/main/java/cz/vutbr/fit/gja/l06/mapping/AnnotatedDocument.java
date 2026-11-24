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

/**
 * <b>L06-E06 - Mapping with annotations and with orm.xml</b>
 *
 * <p><b>Demonstrates:</b> the annotation-based half of the simple mapping example;
 * {@link XmlDocument} is the same kind of object mapped by META-INF/orm.xml instead.</p>
 *
 * <p><b>Slides:</b> GJA 6 (Java Persistence API and Hibernate); slide numbers still to be filled in the catalog.</p>
 *
 * <p><b>Try it:</b> Lecture 6 &gt; L06-E06, press "Run": both entities are stored and read back,
 * and the {@code @Transient} field is not stored.</p>
 *
 * <p><b>Pitfall:</b> basic-field LAZY is a hint and may require bytecode enhancement.</p>
 */
@Entity @Table(name = "gja_annotated_document")
public class AnnotatedDocument {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "label", nullable = false, length = 80)
    private String label;
    // PITFALL: LAZY on a basic field is only a hint; Hibernate loads it eagerly
    // unless bytecode enhancement is enabled.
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
