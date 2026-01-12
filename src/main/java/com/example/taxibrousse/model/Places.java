package com.example.taxibrousse.model;

import jakarta.persistence.*;

@Entity
@Table(name = "places")
public class Places {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Integer numero_place;

    private String nom;

    @ManyToOne
    @JoinColumn(name = "id_1", nullable = false)
    private Voiture voiture;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getNumero_place() {
        return numero_place;
    }

    public void setNumero_place(Integer numero_place) {
        this.numero_place = numero_place;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Voiture getVoiture() {
        return voiture;
    }

    public void setVoiture(Voiture voiture) {
        this.voiture = voiture;
    }
}