package cz.vutbr.fit.gja.l04.singleton;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * <b>L04-E03 - Singleton Session Bean (dependency target)</b>
 *
 * <p><b>Demonstrates:</b> eager initialization with {@code @Startup} and deterministic
 * startup ordering when another {@code @Singleton} declares {@code @DependsOn("SecondaryBean")}.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slide 14.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Singleton Session Bean and check the startup log:
 * {@code SecondaryBean} always initializes before {@code PrimaryBean}, regardless of
 * alphabetical or deployment scan order.</p>
 *
 * <p><b>Pitfall:</b> without {@code @Startup}, a {@code @Singleton} is initialized lazily on
 * its first client call, which hides startup configuration errors until runtime.</p>
 *
 * @see PrimaryBean
 * @see jakarta.ejb.Singleton
 * @see jakarta.ejb.Startup
 */
@Startup
@Singleton(name = "SecondaryBean")
public class SecondaryBean {

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    private String startupEvent;

    @PostConstruct
    void init() {
        // Recorded at deployment time so the UI can prove initialization order.
        startupEvent = LocalTime.now().format(TIME_FMT)
                + " — SecondaryBean @PostConstruct executed (instance @"
                + Integer.toHexString(System.identityHashCode(this)) + ")";
    }

    @Lock(LockType.READ)
    public String getStartupEvent() {
        return startupEvent;
    }
}