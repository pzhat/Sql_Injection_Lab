package sql_injection.controller;

import sql_injection.dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDAO dao = new UserDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            if (dao.registerUser(username, password)) {
                HttpSession session = req.getSession();
                session.setAttribute("username", username);
                resp.getWriter().println("Registered as: " + username);
            } else {
                resp.getWriter().println("Registration failed");
            }
        } catch (Exception e) {
            resp.getWriter().println("Error: " + e.getMessage());
        }
    }
}