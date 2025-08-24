<%@ page import="sql_injection.dao.UserDAO" %>
<%@ page import="sql_injection.model.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>SQL Injection Challenge - Level 10</title>
  <style>
    body {
      font-family: Consolas, monospace;
      background-color: #1e1e2f;
      color: #e0e0e0;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
    }
    .container {
      background-color: #2c2f48;
      padding: 30px 40px;
      border-radius: 10px;
      box-shadow: 0 0 15px rgba(0,0,0,0.4);
      width: 400px;
      text-align: center;
    }
    h2 {
      color: #ffd700;
      margin-bottom: 25px;
    }
    input[type="text"] {
      width: 90%;
      padding: 10px;
      margin: 10px 0;
      border: none;
      border-radius: 5px;
      background-color: #3a3d5c;
      color: #fff;
    }
    input[type="submit"] {
      background-color: #ff6600;
      color: white;
      padding: 10px 25px;
      border: none;
      border-radius: 5px;
      cursor: pointer;
      margin-top: 15px;
    }
    input[type="submit"]:hover {
      background-color: #e65c00;
    }
    .message {
      margin-top: 20px;
      font-weight: bold;
    }
    .success {
      color: #00ff99;
    }
    .error {
      color: #ff6666;
    }
  </style>
</head>
<body>
<div class="container">
  <h2>Level 10: Login Challenge</h2>

  <form method="post">
    <input type="text" name="username" placeholder="Username" /><br>
    <input type="text" name="password" placeholder="Password" /><br>
    <input type="submit" value="Login" />
  </form>

  <div class="message">
    <%
      String username = request.getParameter("username");
      String password = request.getParameter("password");

      if (username != null && password != null) {
        try {
          UserDAO dao = new UserDAO();
          User user = dao.loginLevel10(username, password);

          if (user != null) {
    %>
    <span class="success">Login successful! Welcome, <%= user.getUsername() %>.</span>
    <%
    } else {
    %>
    <span class="error">Login failed. Invalid credentials.</span>
    <%
      }
    } catch (Exception e) {
      // Không hiển thị lỗi ra màn hình để tránh lộ thông tin
      // Có thể log ra console nếu muốn debug:
      // e.printStackTrace();
    %>
    <span class="error">Login failed. Invalid credentials.</span>
    <%
        }
      }
    %>
  </div>
</div>
</body>
</html>
