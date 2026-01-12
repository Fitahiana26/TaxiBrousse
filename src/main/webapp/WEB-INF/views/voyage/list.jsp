<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Voyages</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-4">

    <!-- HEADER -->
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3>📅 Liste des Voyages</h3>
        <a href="${pageContext.request.contextPath}/voyages/new" class="btn btn-primary">
            ➕ Nouveau voyage
        </a>
    </div>

    <!-- TABLE -->
    <table class="table table-bordered table-striped align-middle">

        <thead class="table-dark">
        <tr>
            <th>#</th>
            <th>Gare</th>
            <th>Coopérative</th>
            <th>Voiture</th>
            <th>Trajet</th>
            <th>Date départ</th>
            <th>Durée</th>
            <th>Date arrivée</th>
            <th>Actions</th>
        </tr>
        </thead>

        <tbody>
        <c:forEach items="${voyages}" var="v" varStatus="i">
            <tr>
                <td>${i.count}</td>

                <!-- GARE -->
                <td>
                    ${v.voiture.cooperative.gare.nom}
                </td>

                <!-- COOPERATIVE -->
                <td>
                    ${v.voiture.cooperative.nom}
                </td>

                <!-- VOITURE -->
                <td>
                    ${v.voiture.immatriculation}
                </td>

                <!-- TRAJET -->
                <td>
                    ${v.trajet.villeDepart} → ${v.trajet.villeArrivee}
                </td>

                <!-- DATE DEPART -->
                <td>
                    <fmt:formatDate value="${v.dateDepart}" pattern="dd/MM/yyyy"/>
                </td>

                <!-- DUREE -->
                <td>
                    ${v.dureeHeure}
                </td>

                <!-- DATE ARRIVEE -->
                <td>
                    <fmt:formatDate value="${v.dateArrivee}" pattern="dd/MM/yyyy"/>
                </td>

                <!-- ACTIONS -->
                <td>
                    <a href="${pageContext.request.contextPath}/voyages/edit/${v.id}"
                       class="btn btn-sm btn-warning">
                        ✏️
                    </a>

                    <a href="${pageContext.request.contextPath}/voyages/delete/${v.id}"
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('Supprimer ce voyage ?')">
                        🗑️
                    </a>
                </td>
            </tr>
        </c:forEach>

        <c:if test="${empty voyages}">
            <tr>
                <td colspan="9" class="text-center text-muted">
                    Aucun voyage enregistré
                </td>
            </tr>
        </c:if>

        </tbody>
    </table>

</div>

</body>
</html>
