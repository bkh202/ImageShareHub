package Org.Hibernate.upload;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import services.PasswordService;

import java.io.IOException;
import java.sql.Timestamp;

import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;

import Entity.Hiberenate.User;

@WebServlet("/reset-password")
public class ResetPasswordServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private PasswordService passwordService = new PasswordService();
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String token = request.getParameter("token");
        
        if (token == null || token.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/login?error=InvalidToken");
            return;
        }
        // Verify token exists and is not expired
        User user = passwordService.getUserByToken(token);
        if (user == null || user.getTokenExpiry().before(new Timestamp(System.currentTimeMillis()))) {
            request.setAttribute("error", "Invalid or expired reset link.");
            request.getRequestDispatcher("/WEB-INF/views/reset-password.jsp").forward(request, response);
            return;
        }
        
        request.setAttribute("token", token);
        request.getRequestDispatcher("/WEB-INF/views/reset-password.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String token = request.getParameter("token");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        
        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Passwords do not match.");
            request.setAttribute("token", token);
            try {
				request.getRequestDispatcher("/WEB-INF/views/reset-password.jsp").forward(request, response);
			} catch (ServletException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            return;
        }
        
        try {
			if (passwordService.resetPassword(token, password)) {
			    response.sendRedirect(request.getContextPath() + "/login?resetSuccess=true");
			} else {
			    request.setAttribute("error", "Invalid or expired reset link.");
			    request.getRequestDispatcher("/WEB-INF/views/reset-password.jsp").forward(request, response);
			}
		} catch (SecurityException | RollbackException | HeuristicMixedException | HeuristicRollbackException
				| SystemException | IOException | ServletException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}