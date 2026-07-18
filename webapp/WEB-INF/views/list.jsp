<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>${title} - Sprint5Bis</title>
</head>
<body>
    <h1>${title}</h1>
    <ul>
<%
    List<?> items = (List<?>) request.getAttribute("items");
    if (items != null) {
        for (Object item : items) {
%>
        <li><%= item %></li>
<%
        }
    }
%>
    </ul>
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
</body>
</html>
