package cz.vutbr.fit.gja.l04.localremote;

/**
 * Common business contract shared by {@link PayloadProcessorLocal} and
 * {@link PayloadProcessorRemote}.
 */
public interface PayloadProcessor {

    /**
     * Mutates the incoming {@link Payload} inside the EJB and returns a diagnostic
     * line showing the object identity hash observed inside the bean.
     */
    String mutatePayload(Payload payload);
}