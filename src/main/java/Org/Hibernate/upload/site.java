package Org.Hibernate.upload;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import Hibernate.DOA.FilesDOA;

/**
 * Servlet implementation class site
 */
@WebServlet("/site")
public class site extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public site() {

	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter("action");
		if (action != null) {
			action = action.toLowerCase();

			switch (action) {
			case "home":
				home(request, response);
				break;
			case "login":
				Login(request, response);
				break;
			case "signup":
				SignUp(request, response);
				break;

			case "dashboard":
				dashboard2(request, response);
				break;
			case "terms":
				trems(request,response);
				break;

			default:
				error(request, response);

			}

		} else {
			error(request, response);
		}
	}

	private void trems(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 request.getRequestDispatcher("/WEB-INF/views/terms.jsp").forward(request, response);
		
	}

	private void SignUp(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("title", "Sign Up");
		request.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(request, response);
		;

	}

	private void Login(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("title", "Login");
		request.setAttribute("registrationStatus", "success");
		request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);

	}

	private void error(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("title", "error");
		request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);

	}

	private void dashboard2(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setAttribute("title", "Dashboard");
		// Check if user is logged in
		HttpSession session = request.getSession(false);
		if (session != null && session.getAttribute("user") != null) {
			// User is logged in, show dashboard
			request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
		} else {
			// User not logged in, show public home page
			request.getRequestDispatcher("/WEB-INF/views/index.jsp").forward(request, response);
		}
	}
	private void dashboard(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setAttribute("title", "dashboard");
		// Check if user is logged in
		request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
	}
	

	private void home(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("title", "Home");

		request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);

	}

}
