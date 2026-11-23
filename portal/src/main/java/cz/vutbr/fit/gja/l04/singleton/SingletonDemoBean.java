package cz.vutbr.fit.gja.l04.singleton;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

/**
 * <b>L04-E03 - Singleton Session Bean (demo backing bean)</b>
 *
 * <p>CDI backing bean for the {@code @Singleton} demo. Delegates actions to
 * {@link PrimaryBean} so the page can display both deploy-time initialization order
 * and live lock/instance diagnostics.</p>
 *
 * @see PrimaryBean
 */
@Named("l04SingletonDemoBean")
@ViewScoped
public class SingletonDemoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private PrimaryBean primaryBean;

    private String callerName = "Student-A";

    /** Invokes a @Lock(LockType.WRITE) business method on the singleton. */
    public void increment() {
        String name = (callerName == null || callerName.isBlank()) ? "Anonymous" : callerName.trim();
        primaryBean.incrementCounter(name);
    }

    /** Invokes a @Lock(LockType.READ) business method on the singleton. */
    public int getCounter() {
        return primaryBean.getSharedCounter();
    }

    public String getSingletonInstanceId() {
        return primaryBean.getInstanceId();
    }

    public List<String> getAccessLog() {
        return primaryBean.getAccessLog();
    }

    public String getAccessLogText() {
        return String.join("\n", getAccessLog());
    }

    public String getCallerName() {
        return callerName;
    }

    public void setCallerName(String callerName) {
        this.callerName = callerName;
    }
}