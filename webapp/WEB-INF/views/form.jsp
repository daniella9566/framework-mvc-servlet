<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Formulaire - Sprint7Bis</title>
</head>
<body>
    <h1>Formulaire de test</h1>
    
    <h2>Formulaire simple (binding de paramètres)</h2>
    <form action="save" method="post">
        <label>Nom: <input type="text" name="nom" required></label><br><br>
        <label>Age: <input type="number" name="age" required></label><br><br>
        <input type="submit" value="Sauvegarder">
    </form>
    
    <h2>Formulaire avec objet (binding d'objet)</h2>
    <form action="saveObject" method="post">
        <label>Nom: <input type="text" name="nom" required></label><br><br>
        <label>Age: <input type="number" name="age" required></label><br><br>
        <input type="submit" value="Sauvegarder l'objet">
    </form>
    
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
</body>
</html>
