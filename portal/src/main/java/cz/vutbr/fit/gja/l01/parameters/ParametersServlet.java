package cz.vutbr.fit.gja.l01.parameters;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Maps this servlet to the URL pattern "/l01/parameters"
@WebServlet(name = "ParametersServlet", urlPatterns = {"/l01/parameters"})
public class ParametersServlet extends HttpServlet {

    // Handles HTTP GET requests (retrieving data from URL query parameters)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Set the response content type and character encoding
        response.setContentType("text/html;charset=UTF-8");
        
        // Retrieve the 'username' parameter from the request query string
        String username = request.getParameter("username");
        if (username == null) {
            username = "Guest"; // Fallback value if parameter is missing
        }

        // Output the HTML response back to the client browser
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"en\">");
            out.println("<head><meta charset=\"UTF-8\"><title>Parameters Example</title></head>");
            out.println("<body>");
            out.println("<h2>GET Parameters Response</h2>");
            out.println("<p>Hello, " + username + "!</p>");
            out.println("<a href=\"form.jsp\">Back to form</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // Handles HTTP POST requests (processing data submitted via HTML forms)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Set the response content type and character encoding
        response.setContentType("text/html;charset=UTF-8");
        
        // Retrieve the 'username' parameter from the request body
        String username = request.getParameter("username");
        if (username == null || username.trim().isEmpty()) {
            username = "Anonymous"; // Fallback value if empty
        }

        // Output the HTML response back to the client browser
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"en\">");
            out.println("<head><meta charset=\"UTF-8\"><title>Parameters Example</title></head>");
            out.println("<body>");
            out.println("<h2>POST Parameters Response</h2>");
            out.println("<p>Data received successfully via POST, " + username + "!</p>");
            out.println("<a href=\"form.jsp\">Back to form</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}