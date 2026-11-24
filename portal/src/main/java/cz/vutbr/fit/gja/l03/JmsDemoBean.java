package cz.vutbr.fit.gja.l03;

import jakarta.annotation.Resource;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.jms.BytesMessage;
import jakarta.jms.JMSConsumer;
import jakarta.jms.JMSContext;
import jakarta.jms.JMSProducer;
import jakarta.jms.MapMessage;
import jakarta.jms.Message;
import jakarta.jms.ObjectMessage;
import jakarta.jms.Queue;
import jakarta.jms.StreamMessage;
import jakarta.jms.TextMessage;
import jakarta.jms.Topic;

import java.util.UUID;

/**
 * <b>L03-E01, E02, E04 - JMS: queue vs topic, JMSContext, message types</b>
 *
 * <p><b>Demonstrates:</b> live JMS examples using the queue and topic defined in WEB-INF/web.xml:
 * one delivery per queue message vs one per topic subscription (E01), the simplified
 * JMSContext API (E02) and the five standard message body types (E04).</p>
 *
 * <p><b>Slides:</b> GJA 3 (Java Message Service); slide numbers still to be filled in the catalog.</p>
 *
 * <p><b>Try it:</b> Lecture 3 &gt; L03-E01 / E02 / E04, press "Run" and read the log.</p>
 *
 * <p><b>Pitfall:</b> a topic only delivers to subscriptions that exist when the message is sent,
 * so the consumers are created before sending. A unique selector keeps one student's messages
 * separate from other runs on the shared destinations.</p>
 */
@Named("l03Jms")
@RequestScoped
public class JmsDemoBean {
    @Inject
    private JMSContext context;

    @Resource(lookup = "java:app/jms/GjaQueue")
    private Queue queue;

    @Resource(lookup = "java:app/jms/GjaTopic")
    private Topic topic;

    private String result = "Press Run to see the messages.";

    /**
     * L03-E01: a queue has one delivery per message, a topic has one per subscription.
     * Consumers are created before sending so topic subscriptions are already active.
     */
    public void queueVsTopic() {
        String id = UUID.randomUUID().toString();
        String selector = "demoId = '" + id + "'";
        try (JMSConsumer queueA = context.createConsumer(queue, selector);
             JMSConsumer queueB = context.createConsumer(queue, selector);
             JMSConsumer topicA = context.createConsumer(topic, selector);
             JMSConsumer topicB = context.createConsumer(topic, selector)) {
            JMSProducer producer = context.createProducer().setProperty("demoId", id);
            producer.send(queue, "one queue message");
            producer.send(topic, "one topic message");
            String qa = queueA.receiveBody(String.class, 1000);
            String qb = queueB.receiveBody(String.class, 1000);
            String ta = topicA.receiveBody(String.class, 1000);
            String tb = topicB.receiveBody(String.class, 1000);
            result = "Queue A: " + qa + "\nQueue B: " + qb
                    + "\nQueue deliveries: " + ((qa == null ? 0 : 1) + (qb == null ? 0 : 1))
                    + "\nTopic A: " + ta + "\nTopic B: " + tb
                    + "\nTopic deliveries: " + ((ta == null ? 0 : 1) + (tb == null ? 0 : 1));
        }
    }

    /** L03-E02: the simplified JMS API replaces much of the boilerplate of the classic API. */
    public void simplifiedApi() {
        String id = UUID.randomUUID().toString();
        try (JMSConsumer consumer = context.createConsumer(queue, "demoId = '" + id + "'")) {
            context.createProducer().setProperty("demoId", id).send(queue, "Hello from JMSContext");
            String received = consumer.receiveBody(String.class, 2000);
            result = "createProducer().send(queue, text)\n"
                    + "createConsumer(queue).receiveBody(String.class)\n"
                    + "Received: " + received;
            // LEGACY: Connection + Session + MessageProducer is the older verbose API.
        }
    }

    /** L03-E04: inspect the five standard JMS message body styles. */
    public void messageTypes() {
        String id = UUID.randomUUID().toString();
        String selector = "demoId = '" + id + "'";
        try (JMSConsumer consumer = context.createConsumer(queue, selector)) {
            JMSProducer producer = context.createProducer().setProperty("demoId", id);
            TextMessage text = context.createTextMessage("plain text");
            MapMessage map = context.createMapMessage();
            map.setString("name", "Ada");
            ObjectMessage object = context.createObjectMessage("serializable value");
            BytesMessage bytes = context.createBytesMessage();
            bytes.writeUTF("binary payload");
            StreamMessage stream = context.createStreamMessage();
            stream.writeString("ordered value");
            producer.send(queue, text);
            producer.send(queue, map);
            producer.send(queue, object);
            producer.send(queue, bytes);
            producer.send(queue, stream);

            Message m1 = consumer.receive(2000);
            Message m2 = consumer.receive(2000);
            Message m3 = consumer.receive(2000);
            Message m4 = consumer.receive(2000);
            Message m5 = consumer.receive(2000);
            if (!(m1 instanceof TextMessage t) || !(m2 instanceof MapMessage mp)
                    || !(m3 instanceof ObjectMessage ob) || !(m4 instanceof BytesMessage by)
                    || !(m5 instanceof StreamMessage st)) {
                result = "Expected five messages, but the queue returned different types or timed out.";
                return;
            }
            result = "TextMessage: " + t.getText() + "\nMapMessage: " + mp.getString("name")
                    + "\nObjectMessage: " + ob.getObject() + "\nBytesMessage: " + by.readUTF()
                    + "\nStreamMessage: " + st.readString();
            // PITFALL: reading a null StreamMessage value as primitive char throws NullPointerException.
        } catch (jakarta.jms.JMSException ex) {
            result = "JMS message conversion failed: " + ex.getMessage();
        }
    }

    public String getResult() { return result; }
}
