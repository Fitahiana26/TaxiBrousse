#password123
$2a$10$fMgALCdjkn8D.rz16kp/zeUElIjJb6MD8s7yRjqGUHXjGvV4ds0Je




📌 Rôles et responsabilités – Version structurée
1️⃣ DEMANDEUR (Requester)

Rôle :

Exprime un besoin d’achat.

Actions principales :

Créer une Demande d’Achat (DA)

Suivre l’état de ses DA

Permissions / accès :

CREATE sur table DA

READ sur table DA

Règles importantes :

❌ Ne valide jamais une DA

❌ Ne transforme jamais DA → BC

2️⃣ ACHETEUR (Buyer)

Rôle :

Exécute les achats à partir des DA approuvées.

Actions principales :

Consulter les DA approuvées

Créer Bon de Commande (BC) à partir d’une DA

Choisir le fournisseur et enregistrer les devis

Permissions / accès :

READ sur table DA

CREATE sur table BC

CREATE / READ sur table Fournisseur

Règles importantes :

❌ Ne valide pas ses propres commandes

❌ Ne réceptionne pas le stock

3️⃣ MAGASINIER (Warehouse Operator)

Rôle :

Personne sur le terrain, gère les flux physiques de stock.

Actions principales :

Enregistrer les entrées et sorties de stock

Vérifier quantité et état des marchandises

Permissions / accès :

CREATE sur table Stock

READ sur table Stock

Règles importantes :

❌ Ne valide pas les ajustements

❌ Ne supervise pas les mouvements

4️⃣ RESPONSABLE STOCK (Warehouse Manager)

Rôle :

Chef du dépôt, supervise le stock.

Actions principales :

Superviser tous les mouvements de stock

Valider les mouvements et ajustements

Permissions / accès :

VALIDATE / APPROVE sur table Stock

Règles importantes :

❌ Ne fait pas les réceptions quotidiennes

✔️ Contrôle l’exécution des mouvements

5️⃣ COMMERCIAL (Sales)

Rôle :

Gère la relation client et les ventes.

Actions principales :

Créer devis / proforma

Créer commandes clients

Vérifier la disponibilité du stock

Suivre l’état des commandes

Permissions / accès :

CREATE sur tables Devis et Commande

READ sur tables Stock et Commande

Règles importantes :

❌ Ne livre pas physiquement

❌ Remise plafonnée sans validation

6️⃣ COMPTABLE (Accountant)

Rôle :

Gère tout ce qui est facture et paiement.

Actions principales :

Émettre et contrôler les factures

Gérer paiements et encaissements

Suivre la comptabilité (TVA, avoirs…)

Permissions / accès :

CREATE / READ / UPDATE sur tables Facture, Paiement, Avoir

READ sur commandes et stock si nécessaire pour rapprochement

Règles importantes :

❌ Ne crée pas de commandes clients

❌ Ne réceptionne pas le stock

7️⃣ ADMINISTRATEUR (Admin)

Rôle :

Responsable technique et configuration de l’application.

Actions principales :

Gérer les utilisateurs et rôles

Configurer les paramètres globaux de l’application

Surveiller la sécurité et les logs

Permissions / accès :

CREATE / READ / UPDATE / DELETE sur tables Users et Roles

READ / MONITOR sur logs et audit

Règles importantes :

❌ Ne fait pas d’opérations métier

✔️ Peut assigner les rôles et droits

🔑 Points clés pour tous les développeurs

Séparation des tâches : Créateur ≠ Validateur.

Règles métier fixes : un rôle ne peut jamais faire le travail de l’autre.

Traçabilité obligatoire : toutes les actions sensibles doivent être journalisées.

Permissions limitées par rôle : CRUD uniquement sur ce qui est nécessaire.

Si tu veux, je peux maintenant te faire un tableau résumé compact pour les devs :

colonnes : Rôle / Ce qu’il fait / Table principale / Permissions / Règles importantes

