package cz.vutbr.fit.gja.l06.cache;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/** Dedicated cacheable entity so other examples keep their normal SQL behavior. */
@Entity @Table(name = "gja_cached_note")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class CachedNote {
    @Id @GeneratedValue
    private Long id;
    private String text;
    protected CachedNote() { }
    public CachedNote(String text) { this.text = text; }
    public Long getId() { return id; }
    public String getText() { return text; }
}
