<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Coopératives</title></head>
<body>

<h2>Liste des coopératives</h2>

<a href="${pageContext.request.contextPath}/cooperatives/new">Ajouter</a>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Gare</th>
        <th>Ville</th>
        <th>Actions</th>
    </tr>

    <c:forEach items="${cooperatives}" var="c">
        <tr>
            <td>${c.id}</td>
            <td>${c.nom}</td>
            <td>${c.gare.nom}</td>
            <td>${c.gare.ville}</td>
            <td>
                <a href="edit/${c.id}">Modifier</a>
                <a href="delete/${c.id}">Supprimer</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
