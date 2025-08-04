package Org.Hibernate.upload;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletResponse;

@jakarta.servlet.annotation.WebFilter("/*")
public class CORPHeadersFilter implements Filter {

    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("Intitialized");
    }

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        if (response instanceof HttpServletResponse) {
            HttpServletResponse httpResp = (HttpServletResponse) response;
            httpResp.setHeader("Cross-Origin-Opener-Policy", "same-origin");
            httpResp.setHeader("Cross-Origin-Embedder-Policy", "require-corp");
            httpResp.setHeader("Cross-Origin-Resource-Policy", "same-origin");
        }

        chain.doFilter(request, response); // Continue with request
    }
  

    @Override
    public void destroy() {
        // Optional: Cleanup logic
    }
}
