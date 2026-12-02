package cz.vutbr.fit.gja.l04.singleton;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.ConcurrencyManagement;
import jakarta.ejb.ConcurrencyManagementType;
import jakarta.ejb.DependsOn;
import jakarta.ejb.EJB;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <b>L04-E03 - Singleton Session Bean: startup order and concurrency</b>
 *
 * <p><b>Demonstrates:</b> a {@code @Singleton} EJB has only <em>one</em> instance per application,
 * shared across all clients. {@code @Startup} forces eager creation at deploy time,
 * {@code @DependsOn} guarantees initialization order, and container-managed concurrency
 * ({@code @Lock}) coordinates concurrent access.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slide 14.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Singleton Session Bean, inspect the startup log,
 * then invoke {@code WRITE} and {@code READ} operations and notice the instance hash stays
 * identical across every call.</p>
 *
 * <p><b>Pitfall:</b> under default {@code ConcurrencyManagementType.CONTAINER}, every method
 * defaults to {@code @Lock(LockType.WRITE)}. Forgetting {@code @Lock(LockType.READ)} on
 * read-only methods serializes all readers unnecessarily and hurts throughput.</p>
 *
 * @see SecondaryBean
 * @see jakarta.ejb.DependsOn
 * @see jakarta.ejb.Lock
 */
@Startup
@Singleton(name = "PrimaryBean")
@DependsOn("SecondaryBean")
@ConcurrencyManagement(ConcurrencyManagementType.CONTAINER)
public class PrimaryBean {

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    @EJB
    private SecondaryBean secondaryBean;

    // Shared mutable state across the whole application — safe because the container
    // enforces @Lock(WRITE) on mutators and @Lock(READ) on readers.
    private int sharedCounter = 0;
    private final List<String> accessLog = new ArrayList<>();

    @PostConstruct
    void init() {
        // Because of @DependsOn("SecondaryBean"), secondaryBean is already initialized here.
        accessLog.add(secondaryBean.getStartupEvent());
        accessLog.add(now() + " — PrimaryBean @PostConstruct executed AFTER SecondaryBean (instance @"
                + instanceId() + ")");
    }

    /**
     * Exclusive write lock: only one thread can enter at a time; blocks all readers and writers.
     */
    @Lock(LockType.WRITE)
    public void incrementCounter(String caller) {
        sharedCounter++;
        accessLog.add(now() + " — [@Lock(WRITE)] " + caller + " incremented counter to "
                + sharedCounter + " on singleton @" + instanceId());
    }

    /**
     * Shared read lock: multiple threads can read concurrently as long as no WRITE lock is active.
     */
    // PITFALL: Without @Lock(LockType.READ), EJB defaults to LockType.WRITE on all methods,
    // turning concurrent reads into a single-threaded bottleneck.
    @Lock(LockType.READ)
    public int getSharedCounter() {
        return sharedCounter;
    }

    @Lock(LockType.READ)
    public List<String> getAccessLog() {
        return Collections.unmodifiableList(accessLog);
    }

    @Lock(LockType.READ)
    public String getInstanceId() {
        return instanceId();
    }

    private String instanceId() {
        return Integer.toHexString(System.identityHashCode(this));
    }

    private String now() {
        return LocalTime.now().format(TIME_FMT);
    }
}