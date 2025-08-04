package Org.Hibernate.upload;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.apache.tomcat.jakartaee.commons.lang3.StringUtils;

import Hibernate.DOA.FilesDOA;


@WebServlet("/register")
public class register extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if("register".equalsIgnoreCase(action)) {
            registerUser(req, resp);
        } else {
            error(req, resp);
        }
    }

    private void registerUser(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        // Get parameters
        String fullname = req.getParameter("fullname");
        String email = req.getParameter("email");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword"); // Fixed parameter name
        String terms = req.getParameter("terms");
        
        // Validate inputs
        if(StringUtils.isAnyBlank(fullname, email, username, password, confirmPassword)) {
            req.setAttribute("error", "All fields are required");
            req.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(req, resp);
            return;
        }
        
        if(!password.equals(confirmPassword)) {
            req.setAttribute("error", "Passwords do not match");
            req.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(req, resp);
            return;
        }
        
        if(terms == null) {
            req.setAttribute("error", "You must agree to the terms of service");
            req.getRequestDispatcher("signup.jsp").forward(req, resp);
            return;
        }
        
        if(!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            req.setAttribute("error", "Invalid email format");
            req.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(req, resp);
            return;
        }
        
        try {
            FilesDOA filesDAO = new FilesDOA();
            
            if(filesDAO.userExists(username, email)) {
                req.setAttribute("error", "Username or email already exists");
                req.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(req, resp);
                return;
            }
            
            // Register user
            filesDAO.SignUpUser(fullname, email, username, password);
            
            // Redirect to login with success message
            resp.sendRedirect(req.getContextPath() + "/site?action=login&success=Registration+successful");
        } catch(Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Registration failed: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(req, resp);
        }
    }
    
    private void error(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setAttribute("title", "error");
        request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
    }
}