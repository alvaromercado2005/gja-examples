package cz.vutbr.fit.gja.spring.di;

import org.springframework.stereotype.Component;

/**
 * The bean that gets injected. {@code @Component} makes Spring create and manage it.
 *
 * <p>Compare with CDI (L02-E06): the same class there needs a scope annotation such as
 * {@code @ApplicationScoped}. In Spring the default scope is already <b>singleton</b>: one instance per
 * application context.</p>
 */
@Component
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
