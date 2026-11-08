package cz.vutbr.fit.gja.l01.session;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// Maps this servlet to the URL pattern "/l01/session"
@WebServlet(name = "SessionServlet", urlPatterns = {"/l01/session"})
public class SessionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        // 1. Manage HttpSession (Server-side storage)
        HttpSession session = request.getSession();
        String sessionUser = (String) session.getAttribute("user");

        // 2. Manage Cookies (Client-side storage)
        String cookieUser = "No Cookie Found";
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("userCookie".equals(cookie.getName())) {
                    cookieUser = cookie.getValue();
                }
            }
        }

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"en\">");
            out.println("<head><meta charset=\"UTF-8\"><title>Session and Cookies Example</title></head>");
            out.println("<body>");
            out.println("<h2>L01-E04: Session Management and Cookies</h2>");
            out.println("<p>Session User: <strong>" + (sessionUser != null ? sessionUser : "Not set") + "</strong></p>");
            out.println("<p>Cookie User: <strong>" + cookieUser + "</strong></p>");
            out.println("<br><a href=\"session-test.jsp\">Back to form</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");

        if (username != null && !username.trim().isEmpty()) {
            // Save data in HttpSession
            HttpSession session = request.getSession();
            session.setAttribute("user", username);

            // Save data in a Cookie (valid for 30 minutes)
            Cookie userCookie = new Cookie("userCookie", username);
            userCookie.setMaxAge(30 * 60); 
            response.addCookie(userCookie);
        }

        // Redirect back to GET method to display results
        response.sendRedirect(request.getContextPath() + "/l01/session");
    }
}