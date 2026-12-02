package cz.vutbr.fit.gja.l04.pool;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * <b>L04-E01 - Stateless Session Bean and the instance pool (demo backing bean)</b>
 *
 * <p>CDI backing bean for the live demo. Calls {@link PoolBean#whoAmI()} five times
 * in a row and collects the results so the page can display them in a log.</p>
 *
 * <p>{@code @RequestScoped} is intentional: this bean itself does not need to
 * survive across requests; only the EJB pool is what we want to observe.</p>
 *
 * @see PoolBean
 */
// PITFALL: bean names must be unique across the whole portal.
// Always prefix with the lecture number to avoid clashes with other lectures' beans.
@Named("l04PoolDemoBean")
@RequestScoped
public class PoolDemoBean {

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final int CALLS = 5;

    // @EJB injects the local no-interface view of the Stateless bean.
    // Using @Inject would also work in Jakarta EE 10, but @EJB makes the
    // EJB nature of the dependency explicit, which is the teaching point here.
    @EJB
    private PoolBean poolBean;

    private final List<String> log = new ArrayList<>();
    private boolean called = false;

    /**
     * Action of the "Call 5 times" button.
     * Makes {@value #CALLS} consecutive calls and records each response.
     * The container is free to dispatch each call to a different pool instance.
     */
    public void callMultipleTimes() {
        log.clear();
        log("Calling PoolBean.whoAmI() " + CALLS + " times...");
        for (int i = 1; i <= CALLS; i++) {
            // Each call is an independent EJB invocation: the container picks
            // whichever pooled instance is available at that moment.
            String identity = poolBean.whoAmI();
            log("Call #" + i + " → " + identity);
        }
        log("Done. Identical hash codes = same instance reused. Different = pool in action.");
        called = true;
    }

    private void log(String message) {
        log.add(LocalTime.now().format(TIME) + "  " + message);
    }

    public String getLogText() {
        return String.join("\n", log);
    }

    public boolean isCalled() {
        return called;
    }
}
