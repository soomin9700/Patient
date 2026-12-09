<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Connexion</title>
</head>
<body>

    <h2>Connexion</h2>

    <form action="./login" method="POST">

        <div>
            <label>Login :</label>
            <input type="text" name="login" required>
        </div>

        <div>
            <label>Mot de passe :</label>
            <input type="password" name="password" required>
        </div>

        <button type="submit">Se connecter</button>

    </form>

    <p style="color:red">${erreur}</p>

</body>
</html>