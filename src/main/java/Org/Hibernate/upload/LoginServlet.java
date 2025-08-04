package Org.Hibernate.upload;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import org.apache.tomcat.jakartaee.commons.lang3.StringUtils;

import Entity.Hiberenate.User;
import Hibernate.DOA.FilesDOA;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password= request.getParameter("password");
		
		if(StringUtils.isAnyBlank(username,password)) {
			request.setAttribute("error", "Username and Password are requied");
			request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
			return;
		}
		
		try {
			FilesDOA filesDOA = new FilesDOA();
			User user = filesDOA.authenticateUser(username,password);
			
			if(user != null) {
				
				HttpSession session = request.getSession();
				session.setAttribute("user", user);
				session.setMaxInactiveInterval(30*60);
				
				 request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
			}else {
				request.setAttribute("error","Invalid username and password");
				request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
			}
		}catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Login failed"+e.getMessage());
			request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
		}
	}

}
