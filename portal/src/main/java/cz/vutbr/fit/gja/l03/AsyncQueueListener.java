package cz.vutbr.fit.gja.l03;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.inject.Inject;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;

/**
 * <b>L03-E03 - Asynchronous JMS reception</b>
 * <p><b>Demonstrates:</b> a container-managed MessageListener receiving outside the web request.</p>
 * <p><b>Slides:</b> GJAe lecture 3, asynchronous consumption.</p>
 * <p><b>Try it:</b> send from the page, then check the inbox after a moment.</p>
 * <p><b>Pitfall:</b> setMessageListener is not allowed on a consumer in the EE web container.</p>
 */
@MessageDriven(activationConfig = {
        @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Queue"),
        @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "java:app/jms/GjaQueue"),
        @ActivationConfigProperty(propertyName = "messageSelector", propertyValue = "demoType = 'async'")
})
public class AsyncQueueListener implements MessageListener {
    @Inject
    private AsyncInbox inbox;

    @Override
    // PITFALL: in the web container JMSConsumer.setMessageListener() is not allowed;
    // asynchronous reception must go through a message-driven bean like this one.
    public void onMessage(Message message) {
        try {
            inbox.record(message.getStringProperty("demoId"), message.getBody(String.class));
        } catch (jakarta.jms.JMSException ex) {
            // A runtime exception asks the container to roll back and redeliver the message.
            throw new IllegalStateException("Could not read asynchronous message", ex);
        }
    }
}
