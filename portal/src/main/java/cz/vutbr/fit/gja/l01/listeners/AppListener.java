package cz.vutbr.fit.gja.l01.listeners;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * <b>L01-E05 - Application listener</b>
 *
 * <p><b>Demonstrates:</b> a {@link ServletContextListener} is called once when the web
 * application starts and once when it stops - before any filter or servlet runs.</p>
 *
 * <p><b>Slides:</b> GJA 1 (Servlets and Java Server Pages), slide 15.</p>
 *
 * <p><b>Try it:</b> Lecture 1 &gt; Filters and Listeners: the first line of the log was
 * written by {@link #contextInitialized} when the portal was deployed.</p>
 *
 * <p><b>Pitfall:</b> the log is shared by all users and threads, so it must be a
 * thread-safe collection stored in the application scope (ServletContext).</p>
 */
@WebListener
public class AppListener implements ServletContextListener {

    /** Name of the ServletContext attribute that the page reads as #{applicationScope.l01FilterLog}. */
    public static final String LOG = "l01FilterLog";

    private static final int MAX_LINES = 15;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // Created here because listeners run before filters are initialised.
        // PITFALL: many request threads append at the same time - a plain ArrayList would break.
        sce.getServletContext().setAttribute(LOG, new ConcurrentLinkedDeque<String>());
        log(sce.getServletContext(), "[APP LISTENER] The web application has started successfully.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Nobody can see the page any more, so this line only goes to the server log.
        sce.getServletContext().log("[APP LISTENER] The web application is shutting down.");
    }

    /**
     * Appends one line to the shared demo log, keeping only the last few lines.
     *
     * @param ctx  the servlet context that holds the log
     * @param line text to add
     */
    @SuppressWarnings("unchecked")
    public static void log(ServletContext ctx, String line) {
        Object attr = ctx.getAttribute(LOG);
        if (attr instanceof Deque<?> deque) {
            Deque<String> lines = (Deque<String>) deque;
            lines.addLast(LocalTime.now().truncatedTo(ChronoUnit.SECONDS) + " " + line);
            while (lines.size() > MAX_LINES) {
                lines.pollFirst();
            }
        }
    }
}
