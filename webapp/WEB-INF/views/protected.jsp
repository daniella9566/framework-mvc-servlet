<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Protected - Sprint10Bis</title>
</head>
<body>
    <h1>Page Protégée</h1>
    <p>Bienvenue, ${username}!</p>
    <p>Cette page nécessite une authentification (@Auth).</p>
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
    <p><a href="logout">Déconnexion</a></p>
</body>
</html>
