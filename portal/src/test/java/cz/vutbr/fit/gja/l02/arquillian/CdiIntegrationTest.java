package cz.vutbr.fit.gja.l02.arquillian;

import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.junit5.ArquillianExtension;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.asset.EmptyAsset;
import org.jboss.shrinkwrap.api.spec.WebArchive;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import cz.vutbr.fit.gja.l02.cdi.OrderBean;
import cz.vutbr.fit.gja.l02.cdi.TaxCalculator;
import jakarta.inject.Inject;

/**
 * <b>L02-E03 - Arquillian and ShrinkWrap Integration Testing</b>
 *
 * <p><b>Demonstrates:</b> deploying a micro-archive into a real container
 * and injecting a CDI bean inside the runtime environment.</p>
 * <p><b>Slides:</b> GJA 2 (Testing, Maven and JAX), slides 16-18.</p>
 * <p><b>Try it:</b> {@code mvn -pl portal test -Dtest=CdiIntegrationTest}. The container is Weld embedded,
 * started inside the test JVM, so it also runs in every normal {@code mvn package}.</p>
 * <p><b>Pitfall:</b> the micro-archive contains only the classes you add with {@code addClass(es)}:
 * a bean that is missing from it (here {@code TaxCalculator}) fails the deployment. Weld embedded
 * provides only CDI, not EJB, JPA or servlets.</p>
 */
@ExtendWith(ArquillianExtension.class)
public class CdiIntegrationTest {

    @Deployment
    public static WebArchive createDeployment() {
        return ShrinkWrap.create(WebArchive.class, "test.war")
                // OrderBean has an @Inject TaxCalculator: the micro-archive must contain BOTH classes,
                // otherwise Weld reports an unsatisfied dependency when it starts.
                .addClasses(OrderBean.class, TaxCalculator.class)
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml");
    }

    @Inject
    private OrderBean orderBean;

    @Test
    @DisplayName("Verify CDI bean injection inside container")
    void testBeanInjection() {
        assertNotNull(orderBean, "The CDI bean should be successfully injected by the container");
    }
}