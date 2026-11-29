package cz.vutbr.fit.gja.l01;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <b>L01-E01 - Servlet lifecycle</b>
 *
 * <p><b>Demonstrates:</b> the container creates ONE instance of the servlet, calls {@code init()} once,
 * calls {@code service()} (which dispatches to {@code doGet()}) for every request, and calls
 * {@code destroy()} once when the application stops. Every call is written to a log together with the
 * time and the {@code hashCode()} of the instance, so you can see that the instance never changes.</p>
 *
 * <p><b>Slides:</b> GJA 1 (Servlets and Java Server Pages), slides 9-14.</p>
 *
 * <p><b>Try it:</b> Lecture 1 &gt; Servlet Lifecycle: press "Call Servlet" a few times and then
 * "Refresh log". The first line is {@code init()} (it ran at deployment, see {@code loadOnStartup}), then
 * {@code service()} + {@code doGet()} for every click, always with the same instance hash.
 * {@code destroy()} only appears in the WildFly log when you redeploy the portal.</p>
 *
 * <p><b>Pitfall:</b> all requests share this one instance, so its fields are shared by all threads
 * (see the counter below and L01-E03).</p>
 *
 * @see jakarta.servlet.http.HttpServlet
 * @see jakarta.servlet.Servlet#init(jakarta.servlet.ServletConfig)
 */
// loadOnStartup = 1: the container calls init() at deployment. Without it, init() would run
// during the FIRST request and that request would be slower.
@WebServlet(name = "LifecycleServlet", urlPatterns = {"/l01/lifecycle-servlet"}, loadOnStartup = 1)
public class LifecycleServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /** Name of the ServletContext attribute that the page reads as #{applicationScope.l01LifecycleLog}. */
    public static final String LOG = "l01LifecycleLog";

    private static final int MAX_LINES = 20;
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    // PITFALL: this field belongs to the ONE servlet instance, so every request thread uses it at the same
    // time. A plain "int" with "calls++" would lose updates; AtomicInteger makes the increment safe.
    private final AtomicInteger calls = new AtomicInteger();

    @Override
    public void init() throws ServletException {
        // The list lives in the ServletContext (application scope), not in this servlet: the page is a
        // different component and can only reach shared data through the context.
        // ConcurrentLinkedDeque: many request threads append to it at the same time.
        getServletContext().setAttribute(LOG, new ConcurrentLinkedDeque<String>());
        record("init() - the container created the servlet and initialised it");
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        record("service() - called by the container for every request");
        // super.service() looks at the HTTP method and calls doGet(), doPost()...
        super.service(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int number = calls.incrementAndGet();
        record("doGet() - request number " + number);

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"en\"><head><meta charset=\"UTF-8\"><title>L01-E01</title></head><body>");
            out.println("<p>Request number <b>" + number + "</b> served by instance <b>@" + hash() + "</b>.</p>");
            out.println("<p>Press <i>Refresh log</i> on the page to see the container calls.</p>");
            out.println("</body></html>");
        }
    }

    @Override
    public void destroy() {
        // The page is gone when the application stops, so this line only reaches the server log.
        getServletContext().log("[LIFECYCLE SERVLET] destroy() - instance @" + hash()
                + " is being removed after " + calls.get() + " request(s)");
    }

    /** @return the identity of this servlet instance in hexadecimal */
    private String hash() {
        return Integer.toHexString(hashCode());
    }

    /**
     * Writes one line to the shared list (shown on the page) and to the server log.
     *
     * @param what the lifecycle call that just happened
     */
    private void record(String what) {
        String line = LocalTime.now().format(TIME) + " " + what + " - instance @" + hash();
        getServletContext().log("[LIFECYCLE SERVLET] " + line);
        Object attr = getServletContext().getAttribute(LOG);
        if (attr instanceof Deque<?> deque) {
            @SuppressWarnings("unchecked")
            Deque<String> lines = (Deque<String>) deque;
            lines.addLast(line);
            while (lines.size() > MAX_LINES) {
                lines.pollFirst();
            }
        }
    }
}
