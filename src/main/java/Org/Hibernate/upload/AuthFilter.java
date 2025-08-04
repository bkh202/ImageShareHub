package Org.Hibernate.upload;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

    // Required no-arg constructor
    public AuthFilter() {
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization code
        System.out.println("AuthFilter initialized");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        
        String path = req.getRequestURI().substring(req.getContextPath().length());
        
        // Skip filter for public resources
        if (path.startsWith("/css/") || path.startsWith("/js/") || 
                path.startsWith("/images/") || path.equals("/login") || 
                path.equals("/register") || path.equals("/site") || 
                path.equals("/index.jsp") || path.equals("/") || 
                path.equals("/forgot-password") ||    // Add this line
                path.equals("/reset-password")) {     // Add this line (if applicable)
                chain.doFilter(request, response);
                return;
            }
            
        
        // Check authentication
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect(req.getContextPath() + "/site?action=login");
            return;
        }
        
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Cleanup code
        System.out.println("AuthFilter destroyed");
    }
    
}