package Org.Hibernate.upload;

import java.io.IOException;

import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import services.PasswordService;

@WebServlet("/forgot-password")
public class ForgotPasswordServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private PasswordService passwordService = new PasswordService();
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	        throws ServletException, IOException {
	    // Retrieve and remove messages from the session
	    String message = (String) request.getSession().getAttribute("message");
	    String error = (String) request.getSession().getAttribute("error");
	    
	    if (message != null) {
	        request.setAttribute("message", message);
	        request.getSession().removeAttribute("message");
	    }
	    if (error != null) {
	        request.setAttribute("error", error);
	        request.getSession().removeAttribute("error");
	    }
	    
	    request.getRequestDispatcher("/WEB-INF/views/forgot-password.jsp")
	           .forward(request, response);
	}
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String email = request.getParameter("email");
        
        try {
            passwordService.requestPasswordReset(email);
            // Use session to persist the message across redirect
            request.getSession().setAttribute("message", 
                "If an account exists with this email, a reset link has been sent.");
        } catch (Exception e) {
            request.getSession().setAttribute("error", 
                "An error occurred. Please try again.");
            e.printStackTrace(); // Log the error
        }
        
        // Redirect to avoid form resubmission
        response.sendRedirect(request.getContextPath() + "/forgot-password");
    }
}