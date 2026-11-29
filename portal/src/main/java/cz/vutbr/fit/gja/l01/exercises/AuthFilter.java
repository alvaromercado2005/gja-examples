package cz.vutbr.fit.gja.l01.exercises;

import jakarta.servlet.Filter;

/**
 * Contract shared by the exercise and its solution (L01-X01).
 *
 * <p>The filter protects the URLs under {@value #PROTECTED_PATTERN}. For every request:</p>
 * <ul>
 *   <li>no session, or a session without the attribute {@value #USER_ATTRIBUTE}: redirect the browser to
 *       {@code contextPath + }{@value #LOGIN_PATH} and do NOT continue the chain;</li>
 *   <li>a session that has the attribute {@value #USER_ATTRIBUTE}: call {@code chain.doFilter} so the request
 *       reaches the servlet or page.</li>
 * </ul>
 *
 * <p>The filter must never create a session: {@code getSession()} and {@code getSession(true)} create one
 * when there is none, so the check would always see a session.</p>
 */
public interface AuthFilter extends Filter {

    /** URL pattern the filter is registered for. */
    String PROTECTED_PATTERN = "/l01/secure/*";

    /** Where anonymous users are sent, relative to the context path. */
    String LOGIN_PATH = "/l01/login.xhtml";

    /** Session attribute that marks a logged-in user. */
    String USER_ATTRIBUTE = "user";
}
