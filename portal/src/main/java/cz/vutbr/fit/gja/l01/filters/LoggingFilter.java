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

import cz.vutbr.fit.gja.l01.listeners.AppListener;

/**
 * <b>L01-E05 - Servlet Filters and Request Interception</b>
 *
 * <p><b>Demonstrates:</b> Intercepting HTTP requests and responses before they reach servlets or JSPs.</p>
 * <p><b>Slides:</b> GJA 1 (Servlets and Java Server Pages), slide 15.</p>
 * <p><b>Try it:</b> Lecture 1 &gt; Filters and Listeners: call the servlet, press "Refresh log"
 * and see the line written before and the line written after the servlet.</p>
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
        // Written to the shared log shown on the L01-E05 page (not System.out, which nobody sees).
        AppListener.log(request.getServletContext(),
                "[LOGGING FILTER] Requested URL: " + httpRequest.getRequestURI());

        // PITFALL: Forgetting to call chain.doFilter() will prevent the request from reaching its destination.
        // Continue the request chain to the target servlet, JSP, or resource
        chain.doFilter(request, response);

        // Runs after the servlet has produced the response: a filter wraps the whole call.
        AppListener.log(request.getServletContext(),
                "[LOGGING FILTER] Response sent for: " + httpRequest.getRequestURI());
    }

    @Override
    public void destroy() {
        // Cleanup code for the filter
    }
}