<html>
<head><title>Gare</title></head>
<body>

<h2>Formulaire Gare</h2>

<form action="${pageContext.request.contextPath}/gares/save" method="post">
    <input type="hidden" name="id" value="${gare.id}" />

    Nom: <input type="text" name="nom" value="${gare.nom}" required /><br>
    Ville: <input type="text" name="ville" value="${gare.ville}" /><br>

    <button type="submit">Enregistrer</button>
</form>

<a href="${pageContext.request.contextPath}/gares">Retour</a>

</body>
</html>

