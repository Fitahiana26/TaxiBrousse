<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Clients</title></head>
<body>

<h2>Liste des clients</h2>

<a href="${pageContext.request.contextPath}/clients/new">Ajouter</a>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Prénom</th>
        <th>Téléphone</th>
        <th>Email</th>
        <th>Actions</th>
    </tr>

    <c:forEach items="${clients}" var="c">
        <tr>
            <td>${c.id}</td>
            <td>${c.nom}</td>
            <td>${c.prenom}</td>
            <td>${c.telephone}</td>
            <td>${c.email}</td>
            <td>
                <a href="edit/${c.id}">Modifier</a>
                <a href="delete/${c.id}">Supprimer</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
