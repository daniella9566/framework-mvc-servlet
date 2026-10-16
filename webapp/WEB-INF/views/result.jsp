<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Résultat - Sprint7Bis</title>
</head>
<body>
    <h1>${message}</h1>
    <p>Nom sauvegardé: ${savedName}</p>
    <p>Age sauvegardé: ${savedAge}</p>
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
    <p><a href="form">Retour au formulaire</a></p>
</body>
</html>
