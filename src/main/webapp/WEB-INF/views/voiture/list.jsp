<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Voitures</title></head>
<body>

<h2>Liste des voitures</h2>

<a href="${pageContext.request.contextPath}/voitures/new">Ajouter</a>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Immatriculation</th>
        <th>Places</th>
        <th>Chauffeur</th>
        <th>Coopérative</th>
        <th>Actions</th>
    </tr>

    <c:forEach items="${voitures}" var="v">
        <tr>
            <td>${v.id}</td>
            <td>${v.immatriculation}</td>
            <td>${v.nombre_place}</td>
            <td>${v.chauffeur.nom}</td>
            <td>${v.cooperative.nom}</td>
            <td>
                <a href="edit/${v.id}">Modifier</a>
                <a href="delete/${v.id}">Supprimer</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
