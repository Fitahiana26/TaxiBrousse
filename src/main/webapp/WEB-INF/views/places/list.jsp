<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Places</title></head>
<body>

<h2>Liste des places</h2>

<a href="${pageContext.request.contextPath}/places/new">Ajouter</a>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Numéro</th>
        <th>Nom</th>
        <th>Voiture</th>
        <th>Actions</th>
    </tr>

    <c:forEach items="${places}" var="p">
        <tr>
            <td>${p.id}</td>
            <td>${p.numero_place}</td>
            <td>${p.nom}</td>
            <td>${p.voiture.immatriculation}</td>
            <td>
                <a href="edit/${p.id}">Modifier</a>
                <a href="delete/${p.id}">Supprimer</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
