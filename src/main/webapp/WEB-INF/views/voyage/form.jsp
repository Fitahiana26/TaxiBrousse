<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Nouveau Voyage</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <script>
        function filtrerCooperatives() {
            let gareId = document.getElementById("gare").value;
            let cooperatives = document.querySelectorAll(".cooperative-option");

            cooperatives.forEach(opt => {
                opt.style.display = (opt.dataset.gare === gareId) ? "block" : "none";
            });
        }

        function filtrerVoitures() {
            let coopId = document.getElementById("cooperative").value;
            let voitures = document.querySelectorAll(".voiture-option");

            voitures.forEach(opt => {
                opt.style.display = (opt.dataset.coop === coopId) ? "block" : "none";
            });
        }
    </script>
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4">

        <h4 class="mb-4">🚐 Création d’un Voyage</h4>

        <form action="${pageContext.request.contextPath}/voyages/save" method="post">

            <!-- GARE -->
            <div class="mb-3">
                <label class="form-label">Gare</label>
                <select id="gare" class="form-select" onchange="filtrerCooperatives()" required>
                    <option value="">-- Choisir une gare --</option>
                    <c:forEach items="${gares}" var="g">
                        <option value="${g.id}">${g.nom}</option>
                    </c:forEach>
                </select>
            </div>

            <!-- COOPERATIVE -->
            <div class="mb-3">
                <label class="form-label">Coopérative</label>
                <select id="cooperative" name="cooperative.id" class="form-select"
                        onchange="filtrerVoitures()" required>
                    <option value="">-- Choisir une coopérative --</option>
                    <c:forEach items="${cooperatives}" var="c">
                        <option class="cooperative-option"
                                data-gare="${c.gare.id}"
                                value="${c.id}"
                                style="display:none">
                            ${c.nom}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <!-- VOITURE -->
            <div class="mb-3">
                <label class="form-label">Voiture</label>
                <select name="voiture.id" class="form-select" required>
                    <option value="">-- Choisir une voiture --</option>
                    <c:forEach items="${voitures}" var="v">
                        <option class="voiture-option"
                                data-coop="${v.cooperative.id}"
                                value="${v.id}"
                                style="display:none">
                            ${v.immatriculation}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <!-- TRAJET -->
            <div class="mb-3">
                <label class="form-label">Trajet</label>
                <select name="trajet.id" class="form-select" required>
                    <option value="">-- Choisir un trajet --</option>
                    <c:forEach items="${trajets}" var="t">
                        <option value="${t.id}">
                            ${t.villeDepart} → ${t.villeArrivee}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <!-- DATE DEPART -->
            <div class="mb-3">
                <label class="form-label">Date départ</label>
                <input type="date" name="dateDepart" class="form-control" required>
            </div>

            <!-- HEURE DEPART -->
            <div class="mb-3">
                <label class="form-label">Heure départ</label>
                <input type="time" name="heureDepart" class="form-control" required>
            </div>

            <!-- DUREE -->
            <div class="mb-3">
                <label class="form-label">Durée du voyage</label>
                <input type="time" name="dureeHeure" class="form-control" required>
            </div>

            <!-- BOUTONS -->
            <div class="d-flex justify-content-end">
                <a href="${pageContext.request.contextPath}/voyages"
                   class="btn btn-secondary me-2">Annuler</a>
                <button type="submit" class="btn btn-primary">Enregistrer</button>
            </div>

        </form>

    </div>
</div>

</body>
</html>
