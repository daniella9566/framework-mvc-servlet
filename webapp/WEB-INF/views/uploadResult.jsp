<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Résultat Upload - Sprint8</title>
</head>
<body>
    <h1>${message}</h1>
    <% if (request.getAttribute("fileName") != null) { %>
        <p>Fichier uploadé: ${fileName}</p>
        <p>Extension: ${extension}</p>
        <p>Taille: ${fileSize} octets</p>
        <% if (request.getAttribute("savedPath") != null) { %>
        <p>Sauvegardé dans: ${savedPath}</p>
        <% } %>
    <% } %>
    <% if (request.getAttribute("error") != null) { %>
        <p style="color:red">${error}</p>
    <% } %>
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
    <p><a href="upload">Uploader un autre fichier</a></p>
</body>
</html>
