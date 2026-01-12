<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Gares</title></head>
<body>

<h2>Liste des gares</h2>

<a href="${pageContext.request.contextPath}/gares/new">Ajouter</a>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Ville</th>
        <th>Actions</th>
    </tr>

    <c:forEach items="${gares}" var="g">
        <tr>
            <td>${g.id}</td>
            <td>${g.nom}</td>
            <td>${g.ville}</td>
            <td>
                <a href="edit/${g.id}">Modifier</a>
                <a href="delete/${g.id}">Supprimer</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
