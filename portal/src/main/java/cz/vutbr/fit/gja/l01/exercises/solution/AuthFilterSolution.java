package cz.vutbr.fit.gja.l01.exercises.solution;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import cz.vutbr.fit.gja.l01.exercises.AuthFilter;

/**
 * <b>L01-X01 - Sample solution.</b>
 *
 * <p>Tested by {@code AuthFilterSolutionTest} on every build. Nothing in the portal lives under
 * {@code /l01/secure/}, so the registered filter never touches the other pages.</p>
 */
// Step 1: the annotation replaces the <filter> and <filter-mapping> elements of web.xml (slide 13).
@WebFilter(urlPatterns = AuthFilter.PROTECTED_PATTERN)
public class AuthFilterSolution implements AuthFilter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // Step 2: PITFALL: getSession() would CREATE a session and the check below would always pass.
        // getSession(false) returns null when there is none.
        HttpSession session = httpRequest.getSession(false);
        if (session == null || session.getAttribute(USER_ATTRIBUTE) == null) {
            httpResponse.sendRedirect(httpRequest.getContextPath() + LOGIN_PATH);
            // return: without it the code below would also run and the request would still go on.
            return;
        }

        // Step 3: the filter wraps the call; the servlet or page runs inside doFilter.
        chain.doFilter(request, response);
    }
}
