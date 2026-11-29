<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- L01-EXT: the VIEW. It contains no logic: it shows what TodoServlet put in the request ("items"). --%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Mini MVC</title>
</head>
<body style="font-family:sans-serif">
    <h3>To-do list (view: JSP)</h3>
    <ul>
        <c:forEach items="${items}" var="item">
            <%-- c:out escapes the text: a user typing <script> sees it as text instead of running it --%>
            <li><c:out value="${item.text}"/></li>
        </c:forEach>
        <c:if test="${empty items}"><li><i>nothing yet</i></li></c:if>
    </ul>
    <form method="post" action="${pageContext.request.contextPath}/l01/mvc/todo">
        <input type="text" name="text" maxlength="80" placeholder="New item" required>
        <button type="submit">Add</button>
        <button type="submit" name="action" value="clear" formnovalidate>Clear</button>
    </form>
</body>
</html>
