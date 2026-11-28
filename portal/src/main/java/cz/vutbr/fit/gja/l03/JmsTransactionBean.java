package cz.vutbr.fit.gja.l03;

import jakarta.annotation.Resource;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.jms.JMSConsumer;
import jakarta.jms.JMSContext;
import jakarta.jms.JMSSessionMode;
import jakarta.jms.Queue;
import jakarta.transaction.UserTransaction;

import java.util.UUID;

/**
 * <b>L03-E05 - Acknowledgement and transaction rollback</b>
 * <p><b>Demonstrates:</b> AUTO_ACKNOWLEDGE, DUPS_OK_ACKNOWLEDGE and JTA rollback.</p>
 * <p><b>Slides:</b> GJAe lecture 3, acknowledgement modes and transactions.</p>
 * <p><b>Try it:</b> run the page and compare a rolled-back send with a committed send.</p>
 * <p><b>Pitfall:</b> CLIENT_ACKNOWLEDGE is not available as a web-container session mode.</p>
 */
@Named("l03Transactions")
@RequestScoped
public class JmsTransactionBean {
    @Inject private JMSContext auto;
    // PITFALL: CLIENT_ACKNOWLEDGE cannot be used for a JMSContext in a Jakarta EE web
    // container; acknowledgement follows the container (or JTA) transaction.
    @Inject @JMSSessionMode(JMSContext.DUPS_OK_ACKNOWLEDGE) private JMSContext dupsOk;
    @Resource(lookup = "java:app/jms/GjaQueue") private Queue queue;
    @Resource private UserTransaction transaction;

    private String result = "Press Run to compare modes and rollback.";

    public void run() {
        String id = UUID.randomUUID().toString();
        String selector = "demoId = '" + id + "'";
        try (JMSConsumer consumer = auto.createConsumer(queue, selector)) {
            transaction.begin();
            auto.createProducer().setProperty("demoId", id).send(queue, "rolled back");
            transaction.rollback();
            String afterRollback = consumer.receiveBody(String.class, 250);

            auto.createProducer().setProperty("demoId", id).send(queue, "committed");
            String committed = consumer.receiveBody(String.class, 2000);
            result = "AUTO session mode: " + auto.getSessionMode()
                    + "\nDUPS_OK session mode: " + dupsOk.getSessionMode()
                    + "\nAfter rollback: " + afterRollback
                    + "\nAfter committed send: " + committed
                    + "\nCLIENT_ACKNOWLEDGE requires a Java SE/app-client session in this specification.";
        } catch (Exception ex) {
            try {
                if (transaction.getStatus() == jakarta.transaction.Status.STATUS_ACTIVE) transaction.rollback();
            } catch (Exception ignored) {
                // Retain the original failure in the displayed result.
            }
            result = "JMS transaction demo failed: " + ex.getMessage();
        }
    }

    public String getResult() { return result; }
}
