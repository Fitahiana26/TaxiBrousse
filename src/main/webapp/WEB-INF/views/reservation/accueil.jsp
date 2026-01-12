<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Réservation - Accueil</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-4">

    <h3 class="mb-4">🎫 Réservation de places</h3>

    <!-- ================= FORMULAIRE RECHERCHE ================= -->
    <form action="${pageContext.request.contextPath}/reservations" method="get" class="row g-3">

        <div class="col-md-3">
            <label>Date</label>
            <input type="date" name="date" class="form-control"
                   value="${param.date}">
        </div>

        <div class="col-md-4">
            <label>Trajet</label>
            <select name="trajetId" class="form-select">
                <option value="">-- Tous les trajets --</option>
                <c:forEach items="${trajets}" var="t">
                    <option value="${t.id}"
                        ${param.trajetId == t.id ? 'selected' : ''}>
                        ${t.villeDepart} → ${t.villeArrivee}
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="col-md-3">
            <label>Coopérative</label>
            <select name="cooperativeId" class="form-select">
                <option value="">-- Toutes --</option>
                <c:forEach items="${cooperatives}" var="c">
                    <option value="${c.id}"
                        ${param.cooperativeId == c.id ? 'selected' : ''}>
                        ${c.nom}
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="col-md-2 d-flex align-items-end">
            <button class="btn btn-primary w-100">
                🔍 Rechercher
            </button>
        </div>

    </form>

    <!-- ================= RESULTATS ================= -->
    <div class="card mt-4 shadow-sm">
        <div class="card-body">

            <h5>🚐 Voyages disponibles</h5>

            <table class="table table-striped mt-3">
                <thead>
                <tr>
                    <th>Date</th>
                    <th>Heure</th>
                    <th>Trajet</th>
                    <th>Voiture</th>
                    <th>Places dispo</th>
                    <th>Action</th>
                </tr>
                </thead>

                <tbody>
                <c:forEach items="${voyages}" var="v">
                    <tr>
                        <td>${v.dateDepart}</td>
                        <td>${v.heureDepart}</td>
                        <td>
                            ${v.trajet.villeDepart}
                            →
                            ${v.trajet.villeArrivee}
                        </td>
                        <td>${v.voiture.immatriculation}</td>
                        <td>
                            <span class="badge bg-success">
                                ${placesDisponibles[v.id]}
                            </span>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/reservations/form/${v.id}"
                               class="btn btn-sm btn-primary">
                                Réserver
                            </a>
                        </td>
                    </tr>
                </c:forEach>

                <c:if test="${empty voyages}">
                    <tr>
                        <td colspan="6" class="text-center text-muted">
                            Aucun voyage trouvé
                        </td>
                    </tr>
                </c:if>

                </tbody>
            </table>

        </div>
    </div>

</div>

</body>
</html>
