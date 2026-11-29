package cz.vutbr.fit.gja.l02.cdi;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * <b>L02-E06 - The bean that gets injected into OrderBean</b>
 *
 * <p><b>Demonstrates:</b> a stateless helper with a scope annotation, so CDI treats it as a bean and
 * can {@code @Inject} it. {@code @ApplicationScoped}: one shared instance for the whole application.</p>
 *
 * <p><b>Slides:</b> GJA 2 (Testing, Maven and JAX), slide 17.</p>
 *
 * <p><b>Try it:</b> Lecture 2 &gt; CDI Injection Order: the log shows when {@link OrderBean} receives it.</p>
 *
 * <p><b>Pitfall:</b> without a scope annotation (and with annotated bean discovery) this class would
 * not be a bean at all, and the injection would fail with an unsatisfied dependency.</p>
 */
@ApplicationScoped
public class TaxCalculator {

    /** VAT rate in percent (Czech standard rate). */
    private static final int VAT_PERCENT = 21;

    /**
     * @param net price without tax
     * @return price with tax, rounded down
     */
    public int withTax(int net) {
        return net * (100 + VAT_PERCENT) / 100;
    }
}
