package cz.vutbr.fit.gja.l01;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <b>L01-E01 - The smallest possible servlet</b>
 *
 * <p><b>Demonstrates:</b> a servlet mapped with {@code @WebServlet} that answers a GET request.
 * The lifecycle itself ({@code init()}, {@code service()}, {@code destroy()}) is shown by
 * {@link LifecycleServlet}, which is the servlet used by the example page.</p>
 *
 * <p><b>Slides:</b> GJA 1 (Servlets and Java Server Pages), slide 18.</p>
 *
 * <p><b>Try it:</b> with the portal running, open {@code http://localhost:8080/gja/l01/hello}:
 * the HTML written by {@code doGet()} appears in the browser.</p>
 *
 * <p><b>Pitfall:</b> there is only one instance for all requests, so instance fields are shared
 * between threads (see L01-E03).</p>
 *
 * @see jakarta.servlet.http.HttpServlet
 */
// Maps this servlet to the URL pattern "/l01/hello"
@WebServlet(name = "HelloServlet", urlPatterns = {"/l01/hello"})
public class HelloServlet extends HttpServlet {

    // PITFALL: doGet() runs on many threads at once on the SAME servlet object - never keep
    // per-request data in fields of this class; use local variables or the request.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set the response content type and character encoding
        response.setContentType("text/html;charset=UTF-8");

        // Write the HTML response back to the client browser
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"en\">");
            out.println("<head><meta charset=\"UTF-8\"><title>L01-E01: Hello Servlet</title></head>");
            out.println("<body>");
            out.println("<h2>L01-E01: Servlet Lifecycle and Basic Request Handling</h2>");
            out.println("<p>Hello from HelloServlet! The backend is successfully communicating with the frontend.</p>");
            out.println("<br><a href=\"lifecycle.jsp\">Back to lifecycle view</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}