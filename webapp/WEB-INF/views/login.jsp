<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Sprint10Bis</title>
</head>
<body>
    <h1>Connexion</h1>
    
    <form action="login" method="post">
        <label>Username: <input type="text" name="username" required></label><br><br>
        <label>Role: 
            <select name="role" required>
                <option value="user">User</option>
                <option value="admin">Admin</option>
            </select>
        </label><br><br>
        <input type="submit" value="Se connecter">
    </form>
    
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
</body>
</html>
