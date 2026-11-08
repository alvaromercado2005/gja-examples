package cz.vutbr.fit.gja.l01;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Maps this servlet to the URL pattern "/l01/hello"
@WebServlet(name = "HelloServlet", urlPatterns = {"/l01/hello"})
public class HelloServlet extends HttpServlet {

    // Handles HTTP GET requests to demonstrate the servlet lifecycle and request processing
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