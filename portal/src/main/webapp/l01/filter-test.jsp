<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Filters and Listeners Test</title>
</head>
<body>
    <h2>L01-E05: Filters and Listeners</h2>
    <p>When you click the link below, the <strong>LoggingFilter</strong> will intercept the request and print a message to your server console (terminal).</p>
    
    <a href="${pageContext.request.contextPath}/l01/hello">Test Filter via HelloServlet</a>
</body>
</html>