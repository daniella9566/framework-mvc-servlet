<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Session - Sprint7Bis</title>
</head>
<body>
    <h1>Test de Session</h1>
    <p>Nombre de visites: ${visitCount}</p>
    <p><a href="session">Rafraîchir (incrémenter le compteur)</a></p>
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
</body>
</html>
