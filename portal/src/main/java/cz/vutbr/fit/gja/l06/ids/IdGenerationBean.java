package cz.vutbr.fit.gja.l06.ids;

import cz.vutbr.fit.gja.l06.model.Customer;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

/**
 * <b>L06-E02 - Identifier generation</b>
 * <p><b>Demonstrates:</b> IDENTITY, SEQUENCE, UUID and a typed custom Hibernate generator.</p>
 * <p><b>Slides:</b> GJAe lecture 6, generated identifiers.</p>
 * <p><b>Try it:</b> run the page and compare four generated values.</p>
 * <p><b>Pitfall:</b> @GenericGenerator is legacy; @IdGeneratorType provides a typed replacement.</p>
 */
@Named("l06Ids")
@RequestScoped
@Transactional
public class IdGenerationBean {
    @PersistenceContext(unitName = "gja") private EntityManager em;
    private String result = "Press Run to generate four IDs.";

    public void run() {
        Customer identity = new Customer("Identity example");
        SequenceTicket sequence = new SequenceTicket();
        UuidTicket uuid = new UuidTicket();
        CustomUser custom = new CustomUser();
        em.persist(identity);
        em.persist(sequence);
        em.persist(uuid);
        em.persist(custom);
        em.flush();
        result = "IDENTITY: " + identity.getId() + "\nSEQUENCE: " + sequence.getId()
                + "\nUUID: " + uuid.getId() + "\n@IdGeneratorType: " + custom.getId();
        // LEGACY: @GenericGenerator(name = "...") uses a stringly typed generator name.
    }

    public String getResult() { return result; }
}
