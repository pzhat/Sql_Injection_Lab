<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>SQLi Level 11</title>
  <style>
    body {
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
      background-color: #f8f9fa;
      margin: 0;
      padding: 0;
    }
    .container {
      max-width: 500px;
      margin: 80px auto;
      padding: 40px;
      background-color: white;
      border-radius: 8px;
      box-shadow: 0 4px 10px rgba(0,0,0,0.1);
    }
    h2 {
      text-align: center;
      color: #343a40;
    }
    label {
      display: block;
      margin-top: 15px;
      font-weight: bold;
      color: #495057;
    }
    input[type="text"],
    input[type="password"],
    select {
      width: 100%;
      padding: 10px;
      margin-top: 5px;
      border: 1px solid #ced4da;
      border-radius: 4px;
    }
    input[type="submit"] {
      margin-top: 20px;
      width: 100%;
      padding: 12px;
      background-color: #007bff;
      border: none;
      color: white;
      font-weight: bold;
      cursor: pointer;
      border-radius: 4px;
    }
    input[type="submit"]:hover {
      background-color: #0056b3;
    }
    .message {
      margin-top: 20px;
      text-align: center;
    }
    .debug {
      margin-top: 30px;
      padding: 15px;
      background-color: #f1f3f5;
      border: 1px dashed #adb5bd;
      border-radius: 4px;
      font-family: monospace;
      white-space: pre-wrap;
      word-wrap: break-word;
    }
  </style>
</head>
<body>
<div class="container">
  <h2>SQL Injection Lab - Level 11</h2>
  <form method="post" action="login">
    <label for="username">Username:</label>
    <input type="text" id="username" name="username" required>

    <label for="password">Password:</label>
    <input type="password" id="password" name="password" required>

    <input type="hidden" name="level" value="11">

    <input type="submit" value="Login">
  </form>

  <div class="message">
    <%= request.getAttribute("message") != null ? request.getAttribute("message") : "" %>
  </div>

  <% if (request.getAttribute("debugSQL") != null) { %>
  <div class="debug">
    <strong>Debug SQL:</strong><br>
    <%= request.getAttribute("debugSQL") %>
  </div>
  <% } %>
</div>
</body>
</html>
