package cz.vutbr.fit.gja.l01.exercises;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;

import jakarta.servlet.FilterChain;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The tests of exercise L01-X01, written ONCE and run against both implementations.
 *
 * <p>No server and no mocking library: the request, response, session and chain are tiny fakes built
 * with {@link Proxy}, which records what the filter did with them.</p>
 */
abstract class AbstractAuthFilterTest {

    private AuthFilter filter;

    // What the fakes record.
    private String redirectedTo;
    private int chainCalls;
    private boolean sessionCreated;

    // What the fake request offers.
    private boolean sessionExists;
    private Object userInSession;

    /** @return the implementation to test */
    protected abstract AuthFilter create();

    @BeforeEach
    void setUp() {
        filter = create();
        redirectedTo = null;
        chainCalls = 0;
        sessionCreated = false;
        sessionExists = false;
        userInSession = null;
    }

    @Test
    @DisplayName("Step 1: the class is registered with @WebFilter for /l01/secure/*")
    void registeredWithWebFilter() {
        WebFilter annotation = filter.getClass().getAnnotation(WebFilter.class);
        assertNotNull(annotation, "Add @WebFilter to the class");
        assertTrue(Arrays.asList(annotation.urlPatterns()).contains(AuthFilter.PROTECTED_PATTERN)
                        || Arrays.asList(annotation.value()).contains(AuthFilter.PROTECTED_PATTERN),
                "The pattern must be " + AuthFilter.PROTECTED_PATTERN);
    }

    @Test
    @DisplayName("Step 2: no session -> redirect to the login page, chain not called")
    void noSessionRedirects() throws Exception {
        run();
        assertEquals("/gja" + AuthFilter.LOGIN_PATH, redirectedTo);
        assertEquals(0, chainCalls);
    }

    @Test
    @DisplayName("Step 2: session without a user -> redirect, chain not called")
    void sessionWithoutUserRedirects() throws Exception {
        sessionExists = true;
        run();
        assertEquals("/gja" + AuthFilter.LOGIN_PATH, redirectedTo);
        assertEquals(0, chainCalls);
    }

    @Test
    @DisplayName("Step 2 pitfall: the filter must not create a session")
    void doesNotCreateSession() throws Exception {
        run();
        assertFalse(sessionCreated, "Use getSession(false): getSession() creates a session");
    }

    @Test
    @DisplayName("Step 3: logged-in user -> chain.doFilter is called, no redirect")
    void loggedInUserContinues() throws Exception {
        sessionExists = true;
        userInSession = "anna";
        run();
        assertEquals(1, chainCalls);
        assertNull(redirectedTo);
    }

    private void run() throws Exception {
        HttpSession session = proxy(HttpSession.class, (p, m, a) -> {
            if (m.getName().equals("getAttribute") && AuthFilter.USER_ATTRIBUTE.equals(a[0])) {
                return userInSession;
            }
            return defaultValue(p, m, a);
        });
        HttpServletRequest request = proxy(HttpServletRequest.class, (p, m, a) -> {
            switch (m.getName()) {
                case "getContextPath":
                    return "/gja";
                case "getSession":
                    // getSession() has no argument and means getSession(true).
                    boolean create = a == null || a.length == 0 || (Boolean) a[0];
                    if (create) {
                        sessionCreated = true;
                        sessionExists = true;
                    }
                    return sessionExists ? session : null;
                default:
                    return defaultValue(p, m, a);
            }
        });
        HttpServletResponse response = proxy(HttpServletResponse.class, (p, m, a) -> {
            if (m.getName().equals("sendRedirect")) {
                redirectedTo = (String) a[0];
                return null;
            }
            return defaultValue(p, m, a);
        });
        FilterChain chain = proxy(FilterChain.class, (p, m, a) -> {
            if (m.getName().equals("doFilter")) {
                chainCalls++;
            }
            return null;
        });
        filter.doFilter(request, response, chain);
    }

    private static <T> T proxy(Class<T> type, InvocationHandler handler) {
        return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[] {type}, handler));
    }

    /** Answers the Object methods and returns a neutral value for everything the test does not care about. */
    private static Object defaultValue(Object proxy, Method method, Object[] args) {
        switch (method.getName()) {
            case "hashCode":
                return System.identityHashCode(proxy);
            case "equals":
                return proxy == args[0];
            case "toString":
                return "fake " + method.getDeclaringClass().getSimpleName();
            default:
                break;
        }
        Class<?> r = method.getReturnType();
        if (r == boolean.class) {
            return false;
        }
        if (r == int.class) {
            return 0;
        }
        if (r == long.class) {
            return 0L;
        }
        return null;
    }
}
