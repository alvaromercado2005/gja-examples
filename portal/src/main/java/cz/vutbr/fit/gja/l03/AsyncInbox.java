package cz.vutbr.fit.gja.l03;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Holds the last asynchronous delivery for each demo request ID. */
@ApplicationScoped
public class AsyncInbox {
    private final Map<String, String> deliveries = new ConcurrentHashMap<>();

    public void record(String id, String body) {
        deliveries.put(id, body);
    }

    public String get(String id) {
        return deliveries.get(id);
    }
}
