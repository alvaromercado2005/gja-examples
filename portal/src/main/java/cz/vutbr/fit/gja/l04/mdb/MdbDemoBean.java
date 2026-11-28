package cz.vutbr.fit.gja.l04.mdb;

import jakarta.annotation.Resource;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * <b>L04-E07 - Message-Driven Bean (demo backing bean)</b>
 *
 * <p>Acts as a JMS producer using Jakarta Messaging {@link JMSContext} to send text
 * messages to {@code java:app/jms/GjaQueue}, allowing students to observe asynchronous
 * consumption by {@link GjaQueueMdb}.</p>
 *
 * @see GjaQueueMdb
 */
@Named("l04MdbDemoBean")
@ViewScoped
public class MdbDemoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private JMSContext jmsContext;

    // Matches the shared queue destination defined in web.xml (java:app/jms/GjaQueue).
    @Resource(lookup = "java:app/jms/GjaQueue")
    private Queue gjaQueue;

    @Inject
    private MdbMessageStore messageStore;

    private String messageText = "Hello from EJB producer!";
    private final List<String> producerLog = new ArrayList<>();

    /** Sends a text message asynchronously to GjaQueue. */
    public void sendMessage() {
        String payload = (messageText == null || messageText.isBlank())
                ? "Ping message" : messageText.trim();

        // The property must match the messageSelector of GjaQueueMdb (the queue is shared).
        jmsContext.createProducer().setProperty("gjaDemo", "L04-E07").send(gjaQueue, payload);
        producerLog.add("Producer thread [" + Thread.currentThread().getName()
                + "] sent -> \"" + payload + "\"");
    }

    public void clearLogs() {
        producerLog.clear();
        messageStore.clear();
    }

    public String getProducerLogText() {
        return String.join("\n", producerLog);
    }

    public String getMdbLogText() {
        return String.join("\n", messageStore.getReceivedMessages());
    }

    public String getMessageText() {
        return messageText;
    }

    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }
}