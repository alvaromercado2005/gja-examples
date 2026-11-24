package cz.vutbr.fit.gja.l01.filters;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;

/**
 * <b>L01-E05 - Servlet Filters and Request Interception</b>
 *
 * <p><b>Demonstrates:</b> Intercepting HTTP requests and responses before they reach servlets or JSPs.</p>
 * <p><b>Slides:</b> GJA 1 (Servlets and JSP), slides 41-50.</p>
 * <p><b>Try it:</b> Navigate to any /l01/* URL and check the server console or logs to see the filter interception.</p>
 * <p><b>Pitfall:</b> Always call chain.doFilter(request, response) inside a filter; forgetting it will hang the client request indefinitely.</p>
 */
@WebFilter(filterName = "LoggingFilter", urlPatterns = {"/l01/*"})
public class LoggingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization code for the filter
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        System.out.println("[LOGGING FILTER] Requested URL: " + httpRequest.getRequestURI());

        // PITFALL: Forgetting to call chain.doFilter() will prevent the request from reaching its destination.
        // Continue the request chain to the target servlet, JSP, or resource
        chain.doFilter(request, response);
        
        System.out.println("[LOGGING FILTER] Response sent for: " + httpRequest.getRequestURI());
    }

    @Override
    public void destroy() {
        // Cleanup code for the filter
    }
}