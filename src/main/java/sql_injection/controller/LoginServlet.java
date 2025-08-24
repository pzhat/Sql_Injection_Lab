package sql_injection.controller;

import sql_injection.dao.UserDAO;
import sql_injection.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final UserDAO dao = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String level = req.getParameter("level");

        User user = null;
        String message = "";
        String debugSQL = "";

        try {
            // Xử lý các cấp độ 1 đến 5 trong Servlet
            switch (level) {
                case "1": user = dao.loginLevel1(username, password); break;
                case "2": user = dao.loginLevel2(username, password); break;
                case "3": user = dao.loginLevel3(username, password); break;
                case "4": user = dao.loginLevel4(username, password); break;
                case "5": user = dao.getUserByUsername(username); break;

                // Các cấp độ từ 6 đến 11 sẽ forward đến các JSP
                case "6":
                case "7":
                case "8":
                case "9":
                case "10":
                case "11":
                    req.getRequestDispatcher("/level" + level + ".jsp").forward(req, resp);
                    return;

                default:
                    message = "<span style='color:red'>Invalid level: " + level + "</span>";
                    break;
            }

            debugSQL = dao.getLastQuery();

            // Kiểm tra người dùng và thông báo kết quả
            if (user != null && "admin".equalsIgnoreCase(user.getUsername())) {
                HttpSession session = req.getSession();
                session.setAttribute("username", user.getUsername());
                message = "<span style='color:green'>Login Success! Welcome Admin!</span>";
            } else if (message.isEmpty()) {
                message = "<span style='color:red'>Login failed. Invalid credentials.</span>";
            }

        } catch (Exception e) {
            message = "<span style='color:red'>Error: " + e.getMessage() + "</span>";
            debugSQL = dao.getLastQuery();
        }

        // Trả về kết quả login cho các cấp độ 1-5 (dạng HTML trả về trực tiếp từ Servlet)
        if (level.equals("1") || level.equals("2") || level.equals("3") || level.equals("4") || level.equals("5")) {
            resp.setContentType("text/html;charset=UTF-8");
            resp.getWriter().println("<html><head><title>Login Result</title></head><body>");
            resp.getWriter().println("<h2>SQL Injection Challenge - Level " + level + "</h2>");
            resp.getWriter().println("<p>" + message + "</p>");
            resp.getWriter().println("<p><strong>Debug SQL:</strong><br>" + debugSQL + "</p>");
            resp.getWriter().println("<br><a href='index.jsp'>Back to Home</a>");
            resp.getWriter().println("</body></html>");
        }
    }
}
