<html>
<head><title>Chauffeur</title></head>
<body>

<h2>Formulaire Chauffeur</h2>

<form action="${pageContext.request.contextPath}/chauffeurs/save" method="post">

    ID:
    <input type="text" name="id" value="${chauffeur.id}" required /><br><br>

    Nom:
    <input type="text" name="nom" value="${chauffeur.nom}" /><br><br>

    Numéro permis:
    <input type="number" name="numero_permis" value="${chauffeur.numero_permis}" required /><br><br>

    <button type="submit">Enregistrer</button>
</form>

<a href="${pageContext.request.contextPath}/chauffeurs">Retour</a>

</body>
</html>
