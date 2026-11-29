package cz.vutbr.fit.gja.l01.session;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * <b>L01-E04 - Session Handling and Cookies</b>
 *
 * <p><b>Demonstrates:</b> Managing user sessions on the server side and HTTP cookies on the client side.</p>
 * <p><b>Slides:</b> GJA 1 (Servlets and Java Server Pages), slides 48-49.</p>
 * <p><b>Try it:</b> Submit a username through the form to store it in both the session and a cookie, then observe persistence.</p>
 * <p><b>Pitfall:</b> Always encode cookie values containing spaces or special characters using URLEncoder/URLDecoder, 
 * and escape user output to prevent XSS vulnerabilities.</p>
 */
@WebServlet(name = "SessionServlet", urlPatterns = {"/l01/session"})
public class SessionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        // 1. Manage HttpSession (Server-side storage)
        HttpSession session = request.getSession();
        String sessionUser = (String) session.getAttribute("user");

        // 2. Manage Cookies (Client-side storage) with URLDecoder for safety
        String cookieUser = "No Cookie Found";
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("userCookie".equals(cookie.getName())) {
                    // PITFALL: Always decode cookie values in case they contain URL-encoded spaces or special chars
                    cookieUser = URLDecoder.decode(cookie.getValue(), StandardCharsets.UTF_8);
                }
            }
        }

        // PITFALL: Escape output to prevent XSS attacks
        String safeSessionUser = escapeHtml(sessionUser != null ? sessionUser : "Not set");
        String safeCookieUser = escapeHtml(cookieUser);

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"en\">");
            out.println("<head><meta charset=\"UTF-8\"><title>Session and Cookies Example</title></head>");
            out.println("<body>");
            out.println("<h2>L01-E04: Session Management and Cookies</h2>");
            out.println("<p>Session User: <strong>" + safeSessionUser + "</strong></p>");
            out.println("<p>Cookie User: <strong>" + safeCookieUser + "</strong></p>");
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
            // PITFALL: Encode cookie values using URLEncoder to safely handle spaces and special characters
            String encodedUsername = URLEncoder.encode(username, StandardCharsets.UTF_8);
            Cookie userCookie = new Cookie("userCookie", encodedUsername);
            userCookie.setMaxAge(30 * 60); 
            response.addCookie(userCookie);
        }

        // Redirect back to GET method to display results
        response.sendRedirect(request.getContextPath() + "/l01/session");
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