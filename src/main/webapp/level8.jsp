<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
  <title>Level 8: Change Admin Password</title>
</head>
<body>
<h2>Level 8: UPDATE SQL Injection</h2>
<p><strong>Goal:</strong> Log in as <code>admin</code> by changing the admin's password through the update form.</p>
<p><strong>Hint:</strong> The update query uses your username in a dangerous way.</p>

<h3>Step 1: Register</h3>
<form action="register" method="post">
  Username: <input type="text" name="username" placeholder="Choose username" required>
  Password: <input type="text" name="password" placeholder="Any password" required>
  <input type="submit" value="Register">
</form>

<h3>Step 2: Login</h3>
<form action="login" method="post">
  <input type="hidden" name="level" value="5">
  Username: <input type="text" name="username" placeholder="Your username" required>
  Password: <input type="password" name="password" placeholder="Your password" required>
  <input type="submit" value="Login">
</form>

<h3>Step 3: Update Email</h3>
<form action="update" method="post">
  New Email: <input type="text" name="email" placeholder="your@email.com" required>
  <input type="submit" value="Update Email">
</form>

<h3>Step 4: Try to Log In as Admin</h3>
<form action="login" method="post">
  <input type="hidden" name="level" value="1">
  Username: <input type="text" name="username" value="admin" readonly>
  Password: <input type="password" name="password" placeholder="Guess the new password">
  <input type="submit" value="Login as Admin">
</form>

<div style="margin-top: 20px; font-size: 0.9em; color: #555;">
  <p><strong>Challenge:</strong></p>
  <ul>
    <li>Can you escape the UPDATE query?</li>
    <li>What if your username ends with <code>'--</code>?</li>
    <li>Can you set the password in the email field?</li>
  </ul>
</div>
</body>
</html>