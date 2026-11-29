<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Success - Sprint11</title>
</head>
<body>
    <h1>${message}</h1>
    <p>Username: ${username}</p>
    <p>Roles: ${roles}</p>
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
    <p><a href="protected">Page protégée</a></p>
    <p><a href="admin">Page admin</a></p>
    <p><a href="manager">Page manager</a></p>
</body>
</html>
