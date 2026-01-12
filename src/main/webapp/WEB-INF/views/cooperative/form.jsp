<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Coopérative</title></head>
<body>

<h2>Formulaire Coopérative</h2>

<form action="${pageContext.request.contextPath}/cooperatives/save" method="post">
    <input type="hidden" name="id" value="${cooperative.id}" />

    Nom:
    <input type="text" name="nom" value="${cooperative.nom}" /><br><br>

    Gare:
    <select name="gare.id" required>
        <c:forEach items="${gares}" var="g">
            <option value="${g.id}"
                <c:if test="${cooperative.gare != null && cooperative.gare.id == g.id}">
                    selected
                </c:if>
            >
                ${g.nom} - ${g.ville}
            </option>
        </c:forEach>
    </select><br><br>

    <button type="submit">Enregistrer</button>
</form>

<a href="${pageContext.request.contextPath}/cooperatives">Retour</a>

</body>
</html>
