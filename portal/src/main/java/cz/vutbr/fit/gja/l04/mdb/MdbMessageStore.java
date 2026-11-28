package cz.vutbr.fit.gja.l04.mdb;

import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * <b>L04-E07 - Thread-safe log store for Message-Driven Bean deliveries</b>
 *
 * <p>Because {@link GjaQueueMdb} executes asynchronously on container-managed JMS
 * worker threads (outside any HTTP request or user session), it records received
 * messages into this {@code @ApplicationScoped} store so the web UI can display them.</p>
 *
 * @see GjaQueueMdb
 */
@ApplicationScoped
public class MdbMessageStore {

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    private final List<String> receivedMessages = new CopyOnWriteArrayList<>();

    public void recordDelivery(String payload, String mdbInstanceId) {
        String entry = LocalTime.now().format(TIME_FMT)
                + " | MDB @" + mdbInstanceId
                + " | Thread [" + Thread.currentThread().getName() + "]"
                + " -> Received: \"" + payload + "\"";
        receivedMessages.add(entry);
    }

    public List<String> getReceivedMessages() {
        return Collections.unmodifiableList(receivedMessages);
    }

    public void clear() {
        receivedMessages.clear();
    }
}