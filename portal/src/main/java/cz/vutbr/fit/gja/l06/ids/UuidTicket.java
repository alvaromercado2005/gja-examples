package cz.vutbr.fit.gja.l06.ids;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

/** UUID-backed identifier example. */
@Entity @Table(name = "gja_uuid_ticket")
public class UuidTicket {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    protected UuidTicket() { }
    public UUID getId() { return id; }
}
