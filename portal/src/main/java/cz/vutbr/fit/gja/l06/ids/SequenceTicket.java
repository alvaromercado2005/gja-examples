package cz.vutbr.fit.gja.l06.ids;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/** Sequence-backed identifier example. */
@Entity @Table(name = "gja_sequence_ticket")
public class SequenceTicket {
    @Id
    @SequenceGenerator(name = "ticket_sequence", sequenceName = "gja_ticket_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ticket_sequence")
    private Long id;
    protected SequenceTicket() { }
    public Long getId() { return id; }
}
