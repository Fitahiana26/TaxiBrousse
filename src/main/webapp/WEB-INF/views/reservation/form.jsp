<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Nouvelle réservation</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <script>
        function ajouterPlace() {
            const container = document.getElementById("places-container");
            const first = container.firstElementChild;
            const clone = first.cloneNode(true);
            clone.querySelector("select").value = "";
            container.appendChild(clone);
        }
    </script>
</head>

<body class="bg-light">

<div class="container mt-4">

    <h3>🎫 Nouvelle réservation</h3>

    <!-- ================= VOYAGE ================= -->
    <div class="card mb-3">
        <div class="card-body">
            <strong>Trajet :</strong>
            ${voyage.trajet.villeDepart} →
            ${voyage.trajet.villeArrivee}
            <br>
            <strong>Date :</strong> ${voyage.dateDepart}
            <br>
            <strong>Voiture :</strong> ${voyage.voiture.immatriculation}
        </div>
    </div>

    <!-- ================= FORM ================= -->
    <form action="${pageContext.request.contextPath}/reservations/save" method="post">

        <input type="hidden" name="voyageId" value="${voyage.id}"/>

        <!-- CLIENT -->
        <div class="mb-3">
            <label>Client</label>
            <select name="clientId" class="form-select" required>
                <c:forEach items="${clients}" var="c">
                    <option value="${c.id}">
                        ${c.nom} ${c.prenom} - ${c.telephone}
                    </option>
                </c:forEach>
            </select>
        </div>

        <!-- PLACES -->
        <label>Places</label>
        <div id="places-container">

            <div class="mb-2">
                <select name="placesIds" class="form-select" required>
                    <c:forEach items="${places}" var="p">
                        <c:if test="${!placesOccupees.contains(p.id)}">
                            <option value="${p.id}">
                                Place ${p.numeroPlace}
                            </option>
                        </c:if>
                    </c:forEach>
                </select>
            </div>

        </div>

        <button type="button" class="btn btn-secondary btn-sm mb-3"
                onclick="ajouterPlace()">
            ➕ Ajouter une place
        </button>

        <!-- ACTION -->
        <div class="mt-4">
            <button class="btn btn-success">
                💰 Passer au paiement
            </button>
        </div>

    </form>

</div>

</body>
</html>
