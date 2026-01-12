CREATE TABLE Client(
   id INTEGER,
   nom VARCHAR(50) ,
   prenom VARCHAR(50) ,
   telephone VARCHAR(50)  NOT NULL,
   email VARCHAR(50)  NOT NULL,
   PRIMARY KEY(id)
);

CREATE TABLE gare(
   id INTEGER,
   nom VARCHAR(50)  NOT NULL,
   ville VARCHAR(50) ,
   PRIMARY KEY(id)
);

CREATE TABLE cooperative(
   id INTEGER,
   nom VARCHAR(50) ,
   id_1 INTEGER NOT NULL,
   PRIMARY KEY(id),
   FOREIGN KEY(id_1) REFERENCES gare(id)
);

CREATE TABLE chauffeur(
   id VARCHAR(50) ,
   nom VARCHAR(50) ,
   numero_permis INTEGER NOT NULL,
   PRIMARY KEY(id)
);

CREATE TABLE trajet(
   id INTEGER,
   ville_depart VARCHAR(50) ,
   ville_arrivee VARCHAR(50) ,
   distance_km NUMERIC(5,2)  ,
   prix NUMERIC(15,2)  ,
   PRIMARY KEY(id)
);

CREATE TABLE type_payement(
   id INTEGER,
   libelle VARCHAR(50) ,
   PRIMARY KEY(id)
);

CREATE TABLE voiture(
   id INTEGER,
   immatriculation VARCHAR(50)  NOT NULL,
   nombre_place INTEGER NOT NULL,
   id_1 VARCHAR(50)  NOT NULL,
   id_2 INTEGER NOT NULL,
   PRIMARY KEY(id),
   FOREIGN KEY(id_1) REFERENCES chauffeur(id),
   FOREIGN KEY(id_2) REFERENCES cooperative(id)
);

CREATE TABLE places(
   id INTEGER,
   numero_place INTEGER NOT NULL,
   nom VARCHAR(50) ,
   id_1 INTEGER NOT NULL,
   PRIMARY KEY(id),
   FOREIGN KEY(id_1) REFERENCES voiture(id)
);

CREATE TABLE voyage(
   id INTEGER,
   date_depart DATE,
   duree_heure TIME,
   date_arrivee DATE,
   heure_depart TIME,
   id_1 INTEGER NOT NULL,
   id_2 INTEGER NOT NULL,
   PRIMARY KEY(id),
   FOREIGN KEY(id_1) REFERENCES voiture(id),
   FOREIGN KEY(id_2) REFERENCES trajet(id)
);

CREATE TABLE reservation(
   id INTEGER,
   date_reservation DATE,
   id_1 INTEGER NOT NULL,
   id_2 INTEGER NOT NULL,
   PRIMARY KEY(id),
   FOREIGN KEY(id_1) REFERENCES Client(id),
   FOREIGN KEY(id_2) REFERENCES voyage(id)
);

CREATE TABLE paiement(
   id INTEGER,
   montant NUMERIC(15,2)  ,
   date_paiement TIMESTAMP,
   id_1 INTEGER NOT NULL,
   id_2 INTEGER NOT NULL,
   PRIMARY KEY(id),
   FOREIGN KEY(id_1) REFERENCES type_payement(id),
   FOREIGN KEY(id_2) REFERENCES reservation(id)
);

CREATE TABLE reservation_place(
   id INTEGER,
   id_1 INTEGER,
   PRIMARY KEY(id, id_1),
   FOREIGN KEY(id) REFERENCES places(id),
   FOREIGN KEY(id_1) REFERENCES reservation(id)
);
