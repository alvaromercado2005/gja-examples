package cz.vutbr.fit.gja.spring;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/** Fails the build if the Spring context cannot start (wrong bean, bad configuration, ...). */
@SpringBootTest
class SpringExamplesApplicationTest {

    @Test
    void contextLoads() {
        // Nothing to do: starting the context IS the test.
    }
}
