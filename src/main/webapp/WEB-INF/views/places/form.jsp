<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Place</title></head>
<body>

<h2>Formulaire Place</h2>

<form action="${pageContext.request.contextPath}/places/save" method="post">
    <input type="hidden" name="id" value="${places.id}" />

    Numéro de place:
    <input type="number" name="numero_place" value="${places.numero_place}" required /><br><br>

    Nom:
    <input type="text" name="nom" value="${places.nom}" /><br><br>

    Voiture:
    <select name="voiture.id" required>
        <c:forEach items="${voitures}" var="v">
            <option value="${v.id}"
                <c:if test="${places.voiture != null && places.voiture.id == v.id}">
                    selected
                </c:if>
            >
                ${v.immatriculation}
            </option>
        </c:forEach>
    </select><br><br>

    <button type="submit">Enregistrer</button>
</form>

<a href="${pageContext.request.contextPath}/places">Retour</a>

</body>
</html>
