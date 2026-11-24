package cz.vutbr.fit.gja.l06.mapping;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

/**
 * <b>L06-E06 - Simple mappings</b>
 * <p><b>Demonstrates:</b> @Column, @Lob, @Transient and equivalent orm.xml metadata.</p>
 * <p><b>Slides:</b> GJAe lecture 6, simple field mappings.</p>
 * <p><b>Try it:</b> run the page and inspect the two inserted tables in the SQL log.</p>
 * <p><b>Pitfall:</b> FetchType.LAZY on a basic field is only a provider hint.</p>
 */
@Named("l06Mapping")
@RequestScoped
@Transactional
public class MappingBean {
    @PersistenceContext(unitName = "gja") private EntityManager em;
    private String result = "Press Run to compare annotation and XML mappings.";

    public void run() {
        AnnotatedDocument annotated = new AnnotatedDocument("annotation", "long text");
        XmlDocument xml = new XmlDocument("XML", "long text");
        em.persist(annotated);
        em.persist(xml);
        em.flush();
        em.clear();
        AnnotatedDocument a = em.find(AnnotatedDocument.class, annotated.getId());
        XmlDocument x = em.find(XmlDocument.class, xml.getId());
        result = "Annotation entity: " + a.getLabel() + ", body=" + a.getBody()
                + ", transient hint=" + a.getUiHint()
                + "\nXML-mapped entity: " + x.getLabel() + ", body=" + x.getBody();
    }

    public String getResult() { return result; }
}
