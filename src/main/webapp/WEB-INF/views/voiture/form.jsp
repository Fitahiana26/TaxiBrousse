<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Voiture</title></head>
<body>

<h2>Formulaire Voiture</h2>

<form action="${pageContext.request.contextPath}/voitures/save" method="post">
    <input type="hidden" name="id" value="${voiture.id}" />

    Immatriculation:
    <input type="text" name="immatriculation" value="${voiture.immatriculation}" required /><br><br>

    Nombre de places:
    <input type="number" name="nombre_place" value="${voiture.nombre_place}" required /><br><br>

    Chauffeur:
    <select name="chauffeur.id" required>
        <c:forEach items="${chauffeurs}" var="ch">
            <option value="${ch.id}"
                <c:if test="${voiture.chauffeur != null && voiture.chauffeur.id == ch.id}">
                    selected
                </c:if>
            >
                ${ch.nom} (${ch.id})
            </option>
        </c:forEach>
    </select><br><br>

    Coopérative:
    <select name="cooperative.id" required>
        <c:forEach items="${cooperatives}" var="c">
            <option value="${c.id}"
                <c:if test="${voiture.cooperative != null && voiture.cooperative.id == c.id}">
                    selected
                </c:if>
            >
                ${c.nom} - ${c.gare.nom}
            </option>
        </c:forEach>
    </select><br><br>

    <button type="submit">Enregistrer</button>
</form>

<a href="${pageContext.request.contextPath}/voitures">Retour</a>

</body>
</html>
