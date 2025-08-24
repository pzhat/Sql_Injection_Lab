<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
  <title>Level 7: Leak Admin Password</title>
</head>
<body>
<h2>Level 7: Second-Order SQL Injection</h2>
<p><strong>Goal:</strong> Register an account, log in, and find a way to leak the <code>admin</code>'s password on your profile page.</p>
<p><strong>Hint:</strong> The profile page uses your username in a vulnerable query.</p>

<h3>Step 1: Register</h3>
<form action="register" method="post">
  Username: <input type="text" name="username" placeholder="Choose a username" required>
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

<h3>Step 3: View Profile</h3>
<p>After logging in, <a href="profile">click here to view your profile</a>.</p>
<p>Can you make it show more than just your email?</p>

<div style="margin-top: 20px; font-size: 0.9em; color: #555;">
  <p><strong>Think:</strong></p>
  <ul>
    <li>What happens when you use SQL syntax in the username?</li>
    <li>Is the profile page querying based on your stored username?</li>
    <li>Can you inject a <code>UNION</code> during registration?</li>
  </ul>
</div>
</body>
</html>