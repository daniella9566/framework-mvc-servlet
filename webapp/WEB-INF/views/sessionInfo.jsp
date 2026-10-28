<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Session Info - Sprint9</title>
</head>
<body>
    <h1>Informations de Session</h1>
    <c:if test="${not empty message}">
        <p>${message}</p>
    </c:if>
    <p>Username: ${username}</p>
    <p>Role: ${role}</p>
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
</body>
</html>
