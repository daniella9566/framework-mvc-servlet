<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manager - Sprint11</title>
</head>
<body>
    <h1>Page Manager</h1>
    <p>Bienvenue, ${username}!</p>
    <p>Vos rôles: ${roles}</p>
    <p>Cette page nécessite le rôle admin ou manager (@Auth(role={"admin","manager"})).</p>
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
    <p><a href="logout">Déconnexion</a></p>
</body>
</html>
