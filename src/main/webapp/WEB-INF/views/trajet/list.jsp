<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Trajets</title></head>
<body>

<h2>Liste des trajets</h2>

<a href="${pageContext.request.contextPath}/trajets/new">Ajouter</a>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Départ</th>
        <th>Arrivée</th>
        <th>Distance (km)</th>
        <th>Prix (Ar)</th>
        <th>Actions</th>
    </tr>

    <c:forEach items="${trajets}" var="t">
        <tr>
            <td>${t.id}</td>
            <td>${t.ville_depart}</td>
            <td>${t.ville_arrivee}</td>
            <td>${t.distance_km}</td>
            <td>${t.prix}</td>
            <td>
                <a href="edit/${t.id}">Modifier</a>
                <a href="delete/${t.id}">Supprimer</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
