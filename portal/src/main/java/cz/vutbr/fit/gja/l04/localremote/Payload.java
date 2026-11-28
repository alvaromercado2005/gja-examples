package cz.vutbr.fit.gja.l04.localremote;

import java.io.Serializable;

/**
 * <b>L04-E04 - Mutable parameter object for @Local vs @Remote</b>
 *
 * <p>Used to demonstrate pass-by-reference ({@code @Local}) versus pass-by-value
 * ({@code @Remote}). Implements {@link Serializable} because remote EJB invocations
 * serialize and deserialize every argument across the call boundary.</p>
 *
 * @see PayloadProcessorLocal
 * @see PayloadProcessorRemote
 */
public class Payload implements Serializable {

    private static final long serialVersionUID = 1L;

    private String label;
    private int value;

    public Payload(String label, int value) {
        this.label = label;
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "Payload{label='" + label + "', value=" + value + "}";
    }
}