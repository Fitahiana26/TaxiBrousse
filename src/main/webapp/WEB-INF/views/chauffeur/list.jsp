<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Chauffeurs</title></head>
<body>

<h2>Liste des chauffeurs</h2>

<a href="${pageContext.request.contextPath}/chauffeurs/new">Ajouter</a>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Numéro permis</th>
        <th>Actions</th>
    </tr>

    <c:forEach items="${chauffeurs}" var="ch">
        <tr>
            <td>${ch.id}</td>
            <td>${ch.nom}</td>
            <td>${ch.numero_permis}</td>
            <td>
                <a href="edit/${ch.id}">Modifier</a>
                <a href="delete/${ch.id}">Supprimer</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
