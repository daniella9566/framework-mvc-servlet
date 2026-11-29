<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin - Sprint11</title>
</head>
<body>
    <h1>Page Admin</h1>
    <p>Bienvenue, ${username}!</p>
    <p>Vos rôles: ${roles}</p>
    <p>Cette page nécessite le rôle admin (@Auth(role={"admin"})).</p>
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
    <p><a href="logout">Déconnexion</a></p>
</body>
</html>
