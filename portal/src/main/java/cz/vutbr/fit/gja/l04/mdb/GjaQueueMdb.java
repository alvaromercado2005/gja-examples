package cz.vutbr.fit.gja.l04.mdb;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.inject.Inject;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.jms.TextMessage;

/**
 * <b>L04-E07 - Message-Driven Bean (MDB) consuming from JMS Queue</b>
 *
 * <p><b>Demonstrates:</b> asynchronous message consumption via {@code @MessageDriven}
 * implementing {@link MessageListener}. The EJB container pools MDB instances and
 * invokes {@link #onMessage(Message)} automatically whenever a producer sends a
 * message to {@code java:app/jms/GjaQueue}.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slide 20.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Message-Driven Bean, type a payload and click
 * "Send to GjaQueue". Notice the sender thread returns immediately while the MDB
 * processes the message asynchronously on a separate WildFly JMS worker thread.</p>
 *
 * <p><b>Pitfall:</b> MDBs have no client business interfaces ({@code @Local}/{@code @Remote})
 * and cannot be injected with {@code @EJB}. Also, throwing a {@link RuntimeException}
 * inside {@code onMessage()} rolls back the container transaction and causes the JMS
 * broker to redeliver the same poison message repeatedly.</p>
 *
 * @see MdbDemoBean
 * @see jakarta.ejb.MessageDriven
 * @see jakarta.jms.MessageListener
 */
// LEGACY: Older EJB 3.0 examples used @MessageDriven(mappedName = "QuestionQueue").
// Jakarta EE 10 standardizes portable activationConfig properties with destinationLookup.
// PITFALL: an MDB without a messageSelector takes EVERY message of the queue. GjaQueue is
// shared with the lecture 3 demos, so without the selector this MDB "steals" their messages
// and their synchronous receive() returns null. MdbDemoBean sets the matching property.
@MessageDriven(activationConfig = {
        @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "java:app/jms/GjaQueue"),
        @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Queue"),
        @ActivationConfigProperty(propertyName = "messageSelector", propertyValue = "gjaDemo = 'L04-E07'")
})
public class GjaQueueMdb implements MessageListener {

    @Inject
    private MdbMessageStore messageStore;

    @Override
    public void onMessage(Message message) {
        try {
            String text = (message instanceof TextMessage textMessage)
                    ? textMessage.getText()
                    : message.toString();

            String mdbHash = Integer.toHexString(System.identityHashCode(this));
            messageStore.recordDelivery(text, mdbHash);
        } catch (JMSException ex) {
            // PITFALL: Throwing RuntimeException here rolls back the JTA transaction
            // and triggers broker redelivery; handle or route poison messages carefully.
            throw new IllegalStateException("Failed to read incoming JMS message", ex);
        }
    }
}