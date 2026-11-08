<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Parameters Form</title>
</head>
<body>
    <h2>L01-E02: Request Parameters Example</h2>
    
    <form action="${pageContext.request.contextPath}/l01/parameters" method="POST">
        <label for="username">Enter your name:</label>
        <input type="text" id="username" name="username" required>
        <button type="submit">Submit via POST</button>
    </form>
    
    <br>
    
    <form action="${pageContext.request.contextPath}/l01/parameters" method="GET">
        <label for="username_get">Enter your name:</label>
        <input type="text" id="username_get" name="username" required>
        <button type="submit">Submit via GET</button>
    </form>
</body>
</html>