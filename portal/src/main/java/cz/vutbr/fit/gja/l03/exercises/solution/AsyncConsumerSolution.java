package cz.vutbr.fit.gja.l03.exercises.solution;

import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import java.util.function.Consumer;

/** Sample answer for L03-X01. */
public class AsyncConsumerSolution implements MessageListener {
    private final Consumer<String> inbox;

    public AsyncConsumerSolution(Consumer<String> inbox) { this.inbox = inbox; }

    @Override
    public void onMessage(Message message) {
        try {
            inbox.accept(message.getBody(String.class));
        } catch (JMSException ex) {
            throw new IllegalStateException("Cannot read asynchronous message", ex);
        }
    }
}
