<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Level 6: Integer Injection</title></head>
<body>
<h2>Level 6: Extract Database Version</h2>
<p>Your goal: Find a way to display the MySQL version (<code>@@version</code>) inside the iframe below.</p>
<p>Hint: The content is loaded by ID. No quotes are used.</p>

<form action="content" method="get">
    ID: <input type="text" name="id" placeholder="Enter ID..." value="${param.id}">
    <input type="submit" value="Load Content">
</form>

<h3>Output:</h3>
<iframe src="content?id=${param.id}" style="width:100%;height:300px;"></iframe>

<div style="margin-top: 20px; font-size: 0.9em; color: #555;">
    <p><strong>Rules:</strong></p>
    <ul>
        <li>Do not use single or double quotes.</li>
        <li>Try to make the original query return nothing, then add your own data.</li>
        <li>Use <code>UNION SELECT @@version</code> to solve.</li>
    </ul>
    <p><em>This is a safe environment for learning. Do not attack real systems.</em></p>
</div>
</body>
</html>