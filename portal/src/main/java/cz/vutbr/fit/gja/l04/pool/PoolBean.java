package cz.vutbr.fit.gja.l04.pool;

import jakarta.ejb.Stateless;

/**
 * <b>L04-E01 - Stateless Session Bean and the instance pool</b>
 *
 * <p><b>Demonstrates:</b> WildFly keeps a pool of {@code @Stateless} instances and
 * may dispatch consecutive calls to <em>different</em> instances. Because the bean
 * holds no conversational state, this is safe and transparent to the caller.</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides 8-9 (Stateless Session Bean).</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Stateless &amp; pool, press "Call 5 times"
 * and inspect the identity hash codes in the log. They may differ, proving that
 * distinct pool instances served the requests.</p>
 *
 * <p><b>Pitfall:</b> because any instance can serve any request, instance fields
 * must NEVER be used to store per-client data — they would be shared or lost
 * between calls. Use method-local variables or a {@code @Stateful} bean instead.</p>
 *
 * @see jakarta.ejb.Stateless
 */
@Stateless
public class PoolBean {

    /**
     * Returns a one-line description of THIS instance.
     * The identity hash code is a quick proxy for "object identity":
     * two different values mean two different instances from the pool.
     *
     * <p>Note: identityHashCode is NOT guaranteed to be unique, but collisions
     * are rare enough to illustrate the pool concept clearly.</p>
     */
    public String whoAmI() {
        // Note: the injected EJB reference is a container client proxy; in sequential
        // single-threaded calls WildFly typically reuses the same pooled instance behind it.
        return "PoolBean@" + Integer.toHexString(System.identityHashCode(this));
    }
}
