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
import jakarta.inject.Inject;

/**
 * <b>L02-E03 - Arquillian and ShrinkWrap Integration Testing</b>
 *
 * <p><b>Demonstrates:</b> deploying a micro-archive into a real container
 * and injecting a CDI bean inside the runtime environment.</p>
 * <p><b>Slides:</b> GJA 2 (Testing, Maven and CDI), slides 21-30.</p>
 * <p><b>Pitfall:</b> Requires an active container runtime, so it must be executed
 * under the separate Maven profile (e.g. {@code mvn verify -Pit}).</p>
 */
@ExtendWith(ArquillianExtension.class)
public class CdiIntegrationTest {

    @Deployment
    public static WebArchive createDeployment() {
        return ShrinkWrap.create(WebArchive.class, "test.war")
                .addClass(OrderBean.class)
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