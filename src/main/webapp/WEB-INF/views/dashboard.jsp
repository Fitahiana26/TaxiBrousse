<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard - Taxi Brousse</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f5f6fa;
        }

        /* SIDEBAR */
        .sidebar {
            width: 240px;
            height: 100vh;
            background-color: #212529;
            position: fixed;
            top: 0;
            left: 0;
            padding-top: 20px;
        }

        .sidebar h4 {
            color: #ffffff;
            text-align: center;
            margin-bottom: 30px;
        }

        .sidebar a {
            color: #adb5bd;
            display: block;
            padding: 12px 20px;
            text-decoration: none;
        }

        .sidebar a:hover {
            background-color: #343a40;
            color: #ffffff;
        }

        /* CONTENT */
        .content {
            margin-left: 240px;
            padding: 20px;
        }

        .card {
            border-radius: 12px;
        }

        .card-title {
            font-size: 14px;
            color: #6c757d;
        }

        .card-value {
            font-size: 26px;
            font-weight: bold;
        }
    </style>
</head>

<body>

<!-- SIDEBAR -->
<div class="sidebar">
    <h4>🚐 Taxi-Brousse</h4>
<a href="${pageContext.request.contextPath}/">📊 Dashboard</a>

<a href="${pageContext.request.contextPath}/clients">👤 Clients</a>
<a href="${pageContext.request.contextPath}/gares">🚏 Gares</a>
<a href="${pageContext.request.contextPath}/trajets">🛣️ Trajets</a>

<a href="${pageContext.request.contextPath}/voitures">🚗 Voitures</a>
<a href="${pageContext.request.contextPath}/cooperatives">🏢 Coopératives</a>
<a href="${pageContext.request.contextPath}/chauffeurs">👨‍✈️ Chauffeurs</a>
<a href="${pageContext.request.contextPath}/places">💺 Places</a>
<a href="${pageContext.request.contextPath}/voyages">📅 Voyages</a>
<a href="${pageContext.request.contextPath}/reservations">📝 Réservations</a>


</div>

<!-- CONTENT -->
<div class="content">

    <!-- HEADER -->
    <div class="row mb-4">
        <div class="col">
            <h3>📊 Dashboard – Taxi Brousse National</h3>
            <p class="text-muted">Vue générale du système</p>
        </div>
    </div>

    <!-- CARDS -->
    <div class="row g-3">

        <div class="col-md-3">
            <div class="card p-3 shadow-sm">
                <div class="card-title">Voyages du jour</div>
                <div class="card-value">12</div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card p-3 shadow-sm">
                <div class="card-title">Réservations</div>
                <div class="card-value">34</div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card p-3 shadow-sm">
                <div class="card-title">Voitures actives</div>
                <div class="card-value">8</div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card p-3 shadow-sm">
                <div class="card-title">Recette du jour (Ar)</div>
                <div class="card-value">1 250 000</div>
            </div>
        </div>

    </div>

    <!-- TABLE -->
    <div class="row mt-5">
        <div class="col">
            <div class="card shadow-sm p-3">
                <h5>🚐 Voyages du jour</h5>

                <table class="table table-striped mt-3">
                    <thead>
                    <tr>
                        <th>Trajet</th>
                        <th>Heure départ</th>
                        <th>Voiture</th>
                        <th>Places restantes</th>
                        <th>Statut</th>
                    </tr>
                    </thead>
                    <tbody>
                    <tr>
                        <td>Antananarivo → Toamasina</td>
                        <td>06:00</td>
                        <td>8382 TBA</td>
                        <td>3</td>
                        <td><span class="badge bg-success">En attente</span></td>
                    </tr>
                    <tr>
                        <td>Antananarivo → Mahajanga</td>
                        <td>07:30</td>
                        <td>2498 TAA</td>
                        <td>0</td>
                        <td><span class="badge bg-danger">Complet</span></td>
                    </tr>
                    </tbody>
                </table>

            </div>
        </div>
    </div>

</div>

</body>
</html>
