package cz.vutbr.fit.gja.l01.parameters;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <b>L01-E02 - doGet vs doPost Request Handling</b>
 *
 * <p><b>Demonstrates:</b> How servlets handle HTTP GET (query parameters) and HTTP POST (form body data) requests.</p>
 * <p><b>Slides:</b> GJA 1 (Servlets and Java Server Pages), slides 16-25.</p>
 * <p><b>Try it:</b> Submit data using GET or POST methods and observe how parameters are extracted and processed.</p>
 * <p><b>Pitfall:</b> Always escape user input before rendering it back into HTML to prevent Cross-Site Scripting (XSS) vulnerabilities.</p>
 */
@WebServlet(name = "ParametersServlet", urlPatterns = {"/l01/parameters"})
public class ParametersServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        String username = request.getParameter("username");
        if (username == null) {
            username = "Guest";
        }

        // PITFALL: Directly printing unescaped user input opens the application to XSS attacks.
        // In production or strict environments, use an HTML-escaping utility.
        String safeUsername = escapeHtml(username);

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"en\">");
            out.println("<head><meta charset=\"UTF-8\"><title>Parameters Example</title></head>");
            out.println("<body>");
            out.println("<h2>GET Parameters Response</h2>");
            out.println("<p>Hello, " + safeUsername + "!</p>");
            out.println("<a href=\"form.jsp\">Back to form</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        String username = request.getParameter("username");
        if (username == null || username.trim().isEmpty()) {
            username = "Anonymous";
        }

        // PITFALL: Always escape user input to prevent XSS vulnerabilities.
        String safeUsername = escapeHtml(username);

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"en\">");
            out.println("<head><meta charset=\"UTF-8\"><title>Parameters Example</title></head>");
            out.println("<body>");
            out.println("<h2>POST Parameters Response</h2>");
            out.println("<p>Data received successfully via POST, " + safeUsername + "!</p>");
            out.println("<a href=\"form.jsp\">Back to form</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    /**
     * Helper method to escape special HTML characters and prevent XSS.
     */
    private String escapeHtml(String input) {
        if (input == null) {
            return "";
        }
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }
}