<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Simple SQLi</title></head>
<body>
<h2>Levels 1–5: Login-Based SQLi</h2>
<form action="login" method="post">
    Level:
    <select name="level">
        <option value="1">Level 1: Single Quote (')</option>
        <option value="2">Level 2: Double Quote (")</option>
        <option value="3">Level 3: Inside LOWER()</option>
        <option value="4">Level 4: Combo Blind Sql</option>
        <option value="5">Level 5: UNION Login Bypass</option>
    </select><br><br>
    Username: <input type="text" name="username"><br>
    Password: <input type="password" name="password"><br><br>
    <input type="submit" value="Login">
</form>
</body>
</html>