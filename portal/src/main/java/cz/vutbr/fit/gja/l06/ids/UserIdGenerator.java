package cz.vutbr.fit.gja.l06.ids;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.generator.BeforeExecutionGenerator;
import org.hibernate.generator.EventType;
import org.hibernate.generator.EventTypeSets;

import java.util.EnumSet;
import java.util.concurrent.atomic.AtomicLong;

/** Creates visible, demo-only identifiers such as USR00001. */
public class UserIdGenerator implements BeforeExecutionGenerator {
    // PITFALL: an in-memory counter restarts at 0 after a redeploy and is not shared
    // between servers - fine for a demo, wrong for persistent production data.
    private static final AtomicLong NEXT = new AtomicLong();

    @Override
    public Object generate(SharedSessionContractImplementor session, Object owner,
                           Object currentValue, EventType eventType) {
        // The H2 database is recreated on deployment, so an in-memory sequence is sufficient here.
        return "USR%05d".formatted(NEXT.incrementAndGet());
    }

    @Override
    public EnumSet<EventType> getEventTypes() {
        return EventTypeSets.INSERT_ONLY;
    }
}
