package cz.vutbr.fit.gja.l03;

import jakarta.annotation.Resource;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;

import java.util.UUID;

/** Sends a message to the MDB and lets the browser check its eventual delivery. */
@Named("l03Async")
@RequestScoped
public class AsyncDemoBean {
    @Inject private JMSContext context;
    @Inject private AsyncInbox inbox;
    @Resource(lookup = "java:app/jms/GjaQueue") private Queue queue;

    private String id;
    private String result = "Send a message first.";

    public void send() {
        id = UUID.randomUUID().toString();
        context.createProducer().setProperty("demoType", "async").setProperty("demoId", id)
                .send(queue, "delivered by onMessage()");
        result = "Sent request " + id + ". Press Check to read the asynchronous result.";
    }

    public void check() {
        String body = inbox.get(id);
        result = body == null ? "No delivery yet. Press Check again." : "MDB received: " + body;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getResult() { return result; }
}
