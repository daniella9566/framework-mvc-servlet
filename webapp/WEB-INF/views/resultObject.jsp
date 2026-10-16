<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Résultat Objet - Sprint7Bis</title>
</head>
<body>
    <h1>${message}</h1>
    <p>Personne sauvegardée:</p>
    <p>Nom: ${person.nom}</p>
    <p>Age: ${person.age}</p>
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
    <p><a href="form">Retour au formulaire</a></p>
</body>
</html>
