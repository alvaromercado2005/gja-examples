<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>L01-E07 - JSP Internals</title>
    <link rel="stylesheet" type="text/css" href="../resources/css/style.css">
</head>
<body>
    <div style="padding: 20px; font-family: Arial, sans-serif;">
        <h2>L01-E07: JSP Internals (Scriptlets, Expressions, Declarations)</h2>
        <p><b>Demonstrates:</b> How JSP elements (directives, declarations, scriptlets, and expressions) are translated into Java servlet code.</p>

        <hr/>

        <!-- 1. DECLARATION (<%! ... %>): Defines class-level fields or methods in the generated servlet -->
        <%!
            private int visitCount = 0;

            public synchronized int incrementAndGetVisits() {
                return ++visitCount;
            }
        %>

        <!-- 2. SCRIPTLET (<% ... %>): Executes arbitrary Java code inside the _jspService method -->
        <%
            String clientIp = request.getRemoteAddr();
            String userAgent = request.getHeader("User-Agent");
            int currentVisits = incrementAndGetVisits();
        %>

        <!-- 3. EXPRESSION (<%= ... %>): Evaluates an expression and outputs the result directly to the response -->
        <h3>Request Information</h3>
        <p><b>Client IP Address:</b> <%= clientIp %></p>
        <p><b>User-Agent:</b> <%= userAgent %></p>
        
        <h3>State & Lifecycle</h3>
        <p><b>Total Page Visits (via Declaration & Scriptlet):</b> <%= currentVisits %></p>

        <!-- PITFALL: Putting complex business logic, database queries, or heavy Java code inside JSP scriptlets 
             violates the MVC pattern and makes code hard to maintain. Modern Jakarta EE uses Servlets and CDI Beans instead. -->

        <br/>
        <a href="index.xhtml">Back to L01 Index</a>
    </div>
</body>
</html>