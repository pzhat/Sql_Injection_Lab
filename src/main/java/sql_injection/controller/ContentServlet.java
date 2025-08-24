package sql_injection.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import sql_injection.dao.UserDAO;

import java.io.IOException;

@WebServlet("/content")
public class ContentServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String id = request.getParameter("id");
        try {
            String content = new UserDAO().getContentById(id);
            response.getWriter().println(content);
        } catch (Exception e) {
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}