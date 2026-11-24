package cz.vutbr.fit.gja.l06.ids;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Entity with a custom Hibernate 7 identifier generator. */
@Entity @Table(name = "gja_custom_user")
public class CustomUser {
    @Id @GeneratedUserId
    private String id;
    protected CustomUser() { }
    public String getId() { return id; }
}
