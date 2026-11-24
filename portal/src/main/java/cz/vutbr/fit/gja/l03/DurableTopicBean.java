package cz.vutbr.fit.gja.l03;

import jakarta.annotation.Resource;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.jms.JMSConsumer;
import jakarta.jms.JMSContext;
import jakarta.jms.Topic;

import java.util.UUID;

/**
 * <b>L03-E06 - Shared durable topic subscription</b>
 * <p><b>Demonstrates:</b> a subscription retaining a message while no consumer is active.</p>
 * <p><b>Slides:</b> GJAe lecture 3, durable subscriptions.</p>
 * <p><b>Try it:</b> run the page and observe the message received after reconnecting.</p>
 * <p><b>Pitfall:</b> unsubscribe only after closing the consumer or the subscription remains active.</p>
 */
@Named("l03Durable")
@RequestScoped
public class DurableTopicBean {
    @Inject private JMSContext context;
    @Resource(lookup = "java:app/jms/GjaTopic") private Topic topic;

    private String result = "Press Run to disconnect and reconnect a durable subscriber.";

    public void run() {
        String id = UUID.randomUUID().toString();
        String subscription = "gja-demo-" + id;
        String selector = "demoId = '" + id + "'";
        try {
            // A shared durable subscription does not require a client ID.
            try (JMSConsumer ignored = context.createSharedDurableConsumer(topic, subscription, selector)) {
                // Closing this consumer leaves the subscription in the broker.
            }
            context.createProducer().setProperty("demoId", id).send(topic, "sent while disconnected");
            String received;
            try (JMSConsumer reconnected = context.createSharedDurableConsumer(topic, subscription, selector)) {
                received = reconnected.receiveBody(String.class, 2000);
            }
            // PITFALL: close the durable consumer before unsubscribe(), otherwise the
            // subscription is still active and unsubscribe() fails.
            context.unsubscribe(subscription);
            result = "Consumer disconnected before send().\nReceived after reconnect: " + received
                    + "\nSubscription removed with unsubscribe().";
        } catch (RuntimeException ex) {
            result = "Durable subscription failed: " + ex.getMessage();
        }
    }

    public String getResult() { return result; }
}
