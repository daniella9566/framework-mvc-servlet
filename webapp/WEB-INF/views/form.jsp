<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Formulaire - Sprint7</title>
</head>
<body>
    <h1>Formulaire de test</h1>
    
    <h2>Formulaire simple (binding de paramètres)</h2>
    <form action="save" method="post">
        <label>Nom: <input type="text" name="nom" required></label><br><br>
        <label>Age: <input type="number" name="age" required></label><br><br>
        <input type="submit" value="Sauvegarder">
    </form>
    
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
</body>
</html>
