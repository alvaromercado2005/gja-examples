package cz.vutbr.fit.gja.l01.exercises;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <b>L01-X01 - Exercise: a filter that redirects to the login page</b>
 *
 * <p><b>Slides:</b> GJA 1 (Servlets and Java Server Pages), slides 13-15.</p>
 *
 * <p><b>Task:</b> complete the three TODOs so that the filter follows the rules of {@link AuthFilter}:
 * register it with {@code @WebFilter}, check the session, and continue the chain.</p>
 *
 * <p><b>Check your solution:</b> open {@code AuthFilterExerciseTest} (in src/test/java), remove its
 * {@code @Disabled} line and run {@code mvn -pl portal test}.</p>
 *
 * <p><b>Sample solution:</b> {@code exercises.solution.AuthFilterSolution}. Try first, look later!</p>
 */
// TODO (L01-X01, step 1): register this class as a filter for the pattern AuthFilter.PROTECTED_PATTERN
// by adding the @WebFilter annotation on the line above "public class".
// Hint: the annotation has a urlPatterns member; annotation values must be constants (the interface has one).
public class AuthFilterExercise implements AuthFilter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // TODO (L01-X01, step 2): if there is no session, or the session has no USER_ATTRIBUTE, redirect to
        // httpRequest.getContextPath() + LOGIN_PATH and return, so the request goes no further.
        // Hint: getSession(false) returns null instead of creating a session. Do not use getSession().

        // TODO (L01-X01, step 3): the user is logged in, so let the request continue.
        // Hint: a filter that does not call chain.doFilter() blocks the request (see L01-E05).
    }
}
