package cz.vutbr.fit.gja.jpase;

import cz.vutbr.fit.gja.jpase.smoke.SmokeCheck;
import cz.vutbr.fit.gja.jpase.examples.JpaSeTransactions;
import cz.vutbr.fit.gja.jpase.examples.HibernateBootstrap;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Entry point of the Java SE examples of lecture 6.
 *
 * <pre>
 * mvn -pl jpa-se compile exec:java                               (lists the examples)
 * mvn -pl jpa-se compile exec:java -Dexec.args="L06-E08"         (runs one example)
 * </pre>
 *
 * <p>Examples are registered in {@link #EXAMPLES} under the same ids as the
 * portal catalog. The SMOKE entry verifies the Java SE JPA setup.</p>
 */
public final class Launcher {

    /** id -> example. Ordered as it should appear in the list. */
    private static final Map<String, Runnable> EXAMPLES = new LinkedHashMap<>();

    static {
        EXAMPLES.put("SMOKE", SmokeCheck::run);
        EXAMPLES.put("L06-E08", JpaSeTransactions::run);
        EXAMPLES.put("L06-E09", HibernateBootstrap::run);
    }

    private Launcher() {
    }

    /**
     * @param args the id of the example to run; no argument lists them
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Java SE examples of lecture 6. Run one with -Dexec.args=\"<id>\":");
            EXAMPLES.keySet().forEach(id -> System.out.println("  " + id));
            return;
        }
        Runnable example = EXAMPLES.get(args[0]);
        if (example == null) {
            System.err.println("Unknown example: " + args[0]);
            System.exit(1);
        }
        example.run();
    }
}
