<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Sprint11</title>
</head>
<body>
    <h1>Connexion</h1>
    
    <form action="login" method="post">
        <label>Username: <input type="text" name="username" required></label><br><br>
        <label>Roles (séparés par virgule): <input type="text" name="rolesStr" value="user" required></label><br><br>
        <small>Exemples: user, admin, manager, admin,manager</small><br><br>
        <input type="submit" value="Se connecter">
    </form>
    
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
</body>
</html>
