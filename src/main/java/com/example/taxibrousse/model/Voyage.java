package com.example.taxibrousse.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "voyage")
public class Voyage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "date_depart")
    private LocalDate dateDepart;

    // ✅ AJOUT
    @Column(name = "heure_depart")
    private LocalTime heureDepart;

    @Column(name = "duree_heure")
    private LocalTime dureeHeure;

    @Column(name = "date_arrivee")
    private LocalDate dateArrivee;

    // RELATION AVEC VOITURE
    @ManyToOne
    @JoinColumn(name = "id_1", nullable = false)
    private Voiture voiture;

    // RELATION AVEC TRAJET
    @ManyToOne
    @JoinColumn(name = "id_2", nullable = false)
    private Trajet trajet;

    // ===== CONSTRUCTEURS =====
    public Voyage() {
    }

    // ===== GETTERS & SETTERS =====

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDateDepart() {
        return dateDepart;
    }

    public void setDateDepart(LocalDate dateDepart) {
        this.dateDepart = dateDepart;
    }

    // ✅ GET / SET HEURE DEPART
    public LocalTime getHeureDepart() {
        return heureDepart;
    }

    public void setHeureDepart(LocalTime heureDepart) {
        this.heureDepart = heureDepart;
    }

    public LocalTime getDureeHeure() {
        return dureeHeure;
    }

    public void setDureeHeure(LocalTime dureeHeure) {
        this.dureeHeure = dureeHeure;
    }

    public LocalDate getDateArrivee() {
        return dateArrivee;
    }

    public void setDateArrivee(LocalDate dateArrivee) {
        this.dateArrivee = dateArrivee;
    }

    public Voiture getVoiture() {
        return voiture;
    }

    public void setVoiture(Voiture voiture) {
        this.voiture = voiture;
    }

    public Trajet getTrajet() {
        return trajet;
    }

    public void setTrajet(Trajet trajet) {
        this.trajet = trajet;
    }
}
