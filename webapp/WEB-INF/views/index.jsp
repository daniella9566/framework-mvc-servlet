<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Index - Sprint11</title>
</head>
<body>
    <h1>${message}</h1>
    <ul>
        <li><a href="login">Connexion</a></li>
        <li><a href="protected">Page protégée (@Auth)</a></li>
        <li><a href="admin">Page admin (@Auth(role="admin"))</a></li>
        <li><a href="manager">Page manager (@Auth(role={"admin","manager"}))</a></li>
        <li><a href="logout">Déconnexion</a></li>
    </ul>
</body>
</html>
