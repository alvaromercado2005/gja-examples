package cz.vutbr.fit.gja.l03.exercises;

import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import java.util.function.Consumer;

/**
 * <b>L03-X01 - Exercise: asynchronous consumer</b>
 * <p><b>Task:</b> finish the onMessage() callback used by a container-managed asynchronous consumer, including its error handling.</p>
 * <p><b>Check your solution:</b> remove @Disabled from
 * {@code src/test/java/cz/vutbr/fit/gja/person3/Person3ExerciseTest} and run mvn -pl portal test.</p>
 * <p><b>Sample solution:</b> exercises.solution.AsyncConsumerSolution</p>
 */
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
