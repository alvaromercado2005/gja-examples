package cz.vutbr.fit.gja.l06.interceptor;

import org.hibernate.Interceptor;
import org.hibernate.type.Type;

import java.util.ArrayList;
import java.util.List;

/** Records Hibernate callbacks for one demo Session. */
// PITFALL: old examples extend EmptyInterceptor and override onSave(); in current
// Hibernate implement Interceptor and its default methods such as onPersist().
public class TraceInterceptor implements Interceptor {
    private final List<String> events = new ArrayList<>();

    @Override
    public boolean onPersist(Object entity, Object id, Object[] state, String[] propertyNames, Type[] types) {
        events.add("onPersist " + entity.getClass().getSimpleName());
        return false;
    }

    @Override
    public boolean onLoad(Object entity, Object id, Object[] state, String[] propertyNames, Type[] types) {
        events.add("onLoad id=" + id);
        return false;
    }

    @Override
    public boolean onFlushDirty(Object entity, Object id, Object[] currentState, Object[] previousState,
                                String[] propertyNames, Type[] types) {
        events.add("onFlushDirty id=" + id);
        return false;
    }

    @Override
    public void onRemove(Object entity, Object id, Object[] state, String[] propertyNames, Type[] types) {
        events.add("onRemove id=" + id);
    }

    public List<String> events() { return List.copyOf(events); }
}
