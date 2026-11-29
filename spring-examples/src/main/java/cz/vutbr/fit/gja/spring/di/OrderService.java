package cz.vutbr.fit.gja.spring.di;

import org.springframework.stereotype.Service;

/**
 * <b>L07-E01 - Dependency injection with Spring</b>
 *
 * <p><b>Demonstrates:</b> a {@code @Service} bean that receives its dependency from the Spring container
 * through its constructor. The container finds {@link TaxCalculator} by type and passes it in.</p>
 *
 * <p><b>Slides:</b> GJA 7 (Spring), dependency injection and the Spring container.</p>
 *
 * <p><b>Try it:</b> open <a href="http://localhost:8081/di">http://localhost:8081/di</a>: the page shows the
 * price with tax computed by the injected bean and proves that both beans share one instance.</p>
 *
 * <p><b>Pitfall:</b> never create the dependency with {@code new TaxCalculator()}: Spring would not know
 * about that object, so it could not be replaced in a test or shared as a singleton.</p>
 *
 * @see org.springframework.beans.factory.annotation.Autowired
 */
@Service
public class OrderService {

    private final TaxCalculator taxCalculator;

    // Constructor injection. With ONE constructor, Spring does not even need @Autowired on it.
    // Advantages over a field: the field can be final, the bean cannot exist half-built, and a unit test
    // can simply call new OrderService(fakeCalculator) with no container (CDI has the same style with @Inject).
    // LEGACY: field injection (@Autowired private TaxCalculator taxCalculator;) still works, like
    // @Inject on a field in CDI, but it hides the dependency and needs reflection to test.
    public OrderService(TaxCalculator taxCalculator) {
        this.taxCalculator = taxCalculator;
    }

    /**
     * @param net price without tax
     * @return price with tax
     */
    public int totalWithTax(int net) {
        return taxCalculator.withTax(net);
    }

    /**
     * @param other the calculator that another bean received
     * @return true when this service uses exactly that object
     */
    public boolean usesSameCalculator(TaxCalculator other) {
        return taxCalculator == other;
    }
}
