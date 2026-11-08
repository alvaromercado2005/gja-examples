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

// Intercepts all requests under the "/l01/*" path
@WebFilter(filterName = "LoggingFilter", urlPatterns = {"/l01/*"})
public class LoggingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization code for the filter (if needed)
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        System.out.println("[LOGGING FILTER] Requested URL: " + httpRequest.getRequestURI());

        // Continue the request chain to the target servlet or JSP
        chain.doFilter(request, response);
        
        System.out.println("[LOGGING FILTER] Response sent for: " + httpRequest.getRequestURI());
    }

    @Override
    public void destroy() {
        // Cleanup code for the filter (if needed)
    }
}