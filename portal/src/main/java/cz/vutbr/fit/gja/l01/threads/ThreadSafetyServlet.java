// Demonstrates thread safety in Servlets.
// - unsafeCounter is an instance variable shared across all concurrent requests (not thread-safe).
// - safeCounter is a local variable isolated to the current request thread (thread-safe).

package cz.vutbr.fit.gja.l01.threads;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ThreadSafetyServlet", urlPatterns = {"/l01/threads"})
public class ThreadSafetyServlet extends HttpServlet {

    // DANGER: Instance variable shared across multiple concurrent threads!
    private int unsafeCounter = 0;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        // SAFE: Local variable inside the method (each thread has its own stack)
        int safeCounter = 0;
        
        unsafeCounter++;
        safeCounter++;

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"en\">");
            out.println("<head><meta charset=\"UTF-8\"><title>Thread Safety Example</title></head>");
            out.println("<body>");
            out.println("<h2>L01-E03: Thread Safety Demonstration</h2>");
            out.println("<p>Unsafe Instance Counter (shared across users): <strong>" + unsafeCounter + "</strong></p>");
            out.println("<p>Safe Local Counter (isolated per request): <strong>" + safeCounter + "</strong></p>");
            out.println("<p><em>Tip: Open this link in multiple browser tabs and refresh quickly to see how the unsafe counter behaves.</em></p>");
            out.println("<br><a href=\"thread-test.jsp\">Back to form</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}