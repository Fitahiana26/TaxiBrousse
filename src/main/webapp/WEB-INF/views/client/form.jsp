<html>
<head><title>Client</title></head>
<body>

<h2>Formulaire Client</h2>

<form action="${pageContext.request.contextPath}/clients/save" method="post">
    <input type="hidden" name="id" value="${client.id}" />

    Nom: <input type="text" name="nom" value="${client.nom}" /><br>
    Prénom: <input type="text" name="prenom" value="${client.prenom}" /><br>
    Téléphone: <input type="text" name="telephone" value="${client.telephone}" /><br>
    Email: <input type="text" name="email" value="${client.email}" /><br>

    <button type="submit">Enregistrer</button>
</form>

<a href="${pageContext.request.contextPath}/clients">Retour</a>

</body>
</html>
