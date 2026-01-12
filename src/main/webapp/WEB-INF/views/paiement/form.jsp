<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Paiement</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-4">

    <h3>💳 Paiement</h3>

    <div class="card mb-3">
        <div class="card-body">
            <strong>Client :</strong>
            ${reservation.client.nom} ${reservation.client.prenom}<br>

            <strong>Trajet :</strong>
            ${reservation.voyage.trajet.villeDepart}
            →
            ${reservation.voyage.trajet.villeArrivee}
        </div>
    </div>

    <form action="${pageContext.request.contextPath}/paiement/save" method="post">

        <input type="hidden" name="reservationId" value="${reservation.id}"/>

        <div class="mb-3">
    <label>Nombre de places</label>
    <input type="text"
           class="form-control"
           value="${reservation.reservationPlaces.size()}"
           readonly>
</div>

<div class="mb-3">
    <label>Prix par place</label>
    <input type="text"
           class="form-control"
           value="${reservation.voyage.trajet.prix}"
           readonly>
</div>


        <div class="mb-3">
            <label>Mode de paiement</label>
            <select name="typePayementId" class="form-select" required>
                <c:forEach items="${types}" var="t">
                    <option value="${t.id}">
                        ${t.libelle}
                    </option>
                </c:forEach>
            </select>
        </div>

        <button class="btn btn-success">
            ✅ Valider le paiement
        </button>

    </form>

</div>

</body>
</html>
