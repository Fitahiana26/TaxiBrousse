package com.example.taxibrousse.model;

import jakarta.persistence.*;

@Entity
@Table(name = "chauffeur")
public class Chauffeur {

    @Id
    private String id;

    private String nom;

    @Column(nullable = false)
    private Integer numero_permis;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Integer getNumero_permis() {
        return numero_permis;
    }

    public void setNumero_permis(Integer numero_permis) {
        this.numero_permis = numero_permis;
    }

}
