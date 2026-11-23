package cz.vutbr.fit.gja.l04.localremote;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * <b>L04-E04 - @Local vs @Remote (demo backing bean)</b>
 *
 * <p>Injects the same EJB through both its {@code @Local} and {@code @Remote} views
 * and logs the caller's object state before and after each invocation.</p>
 */
@Named("l04LocalRemoteDemoBean")
@ViewScoped
public class LocalRemoteDemoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private PayloadProcessorLocal localProcessor;

    @EJB
    private PayloadProcessorRemote remoteProcessor;

    private String initialLabel = "Order-42";
    private final List<String> logLines = new ArrayList<>();

    /** Invokes the bean through its @Local interface (pass-by-reference). */
    public void invokeLocal() {
        runComparison("@Local (pass-by-reference)", true);
    }

    /** Invokes the bean through its @Remote interface (pass-by-value). */
    public void invokeRemote() {
        runComparison("@Remote (pass-by-value)", false);
    }

    private void runComparison(String modeLabel, boolean useLocal) {
        logLines.clear();
        String cleanLabel = (initialLabel == null || initialLabel.isBlank())
                ? "Order-42" : initialLabel.trim();

        Payload original = new Payload(cleanLabel, 10);
        String callerHash = Integer.toHexString(System.identityHashCode(original));

        logLines.add("=== " + modeLabel + " ===");
        logLines.add("Before call -> caller identityHash=@" + callerHash + " | " + original);

        // PITFALL: Even though both interfaces are implemented by the exact same
        // Stateless bean in the same WAR, @Remote forces serialization (pass-by-value),
        // so mutations inside the EJB never affect the caller's original instance.
        String insideInfo = useLocal
                ? localProcessor.mutatePayload(original)
                : remoteProcessor.mutatePayload(original);

        logLines.add(insideInfo);
        logLines.add("After call  -> caller identityHash=@" + callerHash + " | " + original);
        logLines.add(useLocal
                ? "Result: SAME object reference — caller's Payload WAS modified."
                : "Result: DIFFERENT copy — caller's Payload is UNCHANGED.");
    }

    public String getLogText() {
        return String.join("\n", logLines);
    }

    public String getInitialLabel() {
        return initialLabel;
    }

    public void setInitialLabel(String initialLabel) {
        this.initialLabel = initialLabel;
    }
}