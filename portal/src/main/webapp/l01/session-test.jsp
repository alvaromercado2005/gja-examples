<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Session and Cookies Test</title>
</head>
<body>
    <h2>L01-E04: Session Management & Cookies</h2>
    <p>Enter your name to save it into an HTTP Session and a Cookie:</p>
    
    <form action="${pageContext.request.contextPath}/l01/session" method="POST">
        <label for="username">User Name:</label>
        <input type="text" id="username" name="username" required>
        <button type="submit">Save to Session & Cookie</button>
    </form>
    
    <br>
    <a href="${pageContext.request.contextPath}/l01/session">Check Current Session & Cookies Status</a>
</body>
</html>