<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Upload - Sprint8</title>
</head>
<body>
    <h1>Upload de fichier (MapFile)</h1>
    
    <form action="upload" method="post" enctype="multipart/form-data">
        <label>Sélectionner un fichier: <input type="file" name="file" required></label><br><br>
        <input type="submit" value="Uploader">
    </form>
    
    <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
</body>
</html>
