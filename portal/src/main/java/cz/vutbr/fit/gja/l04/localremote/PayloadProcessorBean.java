package cz.vutbr.fit.gja.l04.localremote;

import jakarta.ejb.Stateless;

/**
 * <b>L04-E04 - @Local vs @Remote: pass-by-reference vs pass-by-value</b>
 *
 * <p><b>Demonstrates:</b> a single {@code @Stateless} EJB exposing both a {@code @Local}
 * and a {@code @Remote} business interface. Mutating a parameter inside the bean modifies
 * the caller's object when invoked via {@code @Local}, but leaves the caller's object
 * untouched when invoked via {@code @Remote} because the container serializes a copy.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides 16-17.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Local vs Remote interfaces, enter a text label,
 * and click both buttons. Compare the caller's {@code Payload} before and after each call.</p>
 *
 * <p><b>Pitfall:</b> every parameter and return type of a {@code @Remote} method must
 * implement {@link java.io.Serializable}. Passing a non-serializable object works on
 * {@code @Local} but fails with a serialization exception on {@code @Remote}.</p>
 *
 * @see jakarta.ejb.Local
 * @see jakarta.ejb.Remote
 */
@Stateless
public class PayloadProcessorBean implements PayloadProcessorLocal, PayloadProcessorRemote {

    @Override
    public String mutatePayload(Payload payload) {
        // Mutate the parameter received by the bean:
        // - For @Local, 'payload' points to the exact same heap instance as the caller.
        // - For @Remote, 'payload' is a freshly deserialized copy with a different identity hash.
        payload.setLabel(payload.getLabel() + " [mutated in EJB]");
        payload.setValue(payload.getValue() + 100);

        return "Inside EJB  -> identityHash=@"
                + Integer.toHexString(System.identityHashCode(payload))
                + " | " + payload;
    }
}