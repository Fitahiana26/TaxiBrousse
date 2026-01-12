<html>
<head><title>Trajet</title></head>
<body>

<h2>Formulaire Trajet</h2>

<form action="${pageContext.request.contextPath}/trajets/save" method="post">
    <input type="hidden" name="id" value="${trajet.id}" />

    Ville départ:
    <input type="text" name="ville_depart" value="${trajet.ville_depart}" /><br><br>

    Ville arrivée:
    <input type="text" name="ville_arrivee" value="${trajet.ville_arrivee}" /><br><br>

    Distance (km):
    <input type="number" step="0.01" name="distance_km" value="${trajet.distance_km}" /><br><br>

    Prix (Ar):
    <input type="number" step="0.01" name="prix" value="${trajet.prix}" /><br><br>

    <button type="submit">Enregistrer</button>
</form>

<a href="${pageContext.request.contextPath}/trajets">Retour</a>

</body>
</html>
