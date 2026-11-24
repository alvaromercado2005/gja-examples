package cz.vutbr.fit.gja.l03.exercises;

import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import java.util.function.Consumer;

/** L03-X01: finish the callback used by a container-managed asynchronous consumer. */
public class AsyncConsumerExercise implements MessageListener {
    private final Consumer<String> inbox;

    public AsyncConsumerExercise(Consumer<String> inbox) { this.inbox = inbox; }

    @Override
    public void onMessage(Message message) {
        // TODO (L03-X01, step 1): read the message body as String and pass it to inbox.
        // Hint: Message.getBody(String.class) works with JMS 2.0 and later.
        // TODO (L03-X01, step 2): turn a checked JMSException into a runtime failure.
        // Hint: a runtime failure lets the container roll back and redeliver.
    }
}
