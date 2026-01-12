package com.example.taxibrousse.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cooperative")
public class Cooperative {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    @ManyToOne
    @JoinColumn(name = "id_1", nullable = false)
    private Gare gare;

    // getters & setters
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public Gare getGare() {
        return gare;
    }
    public void setGare(Gare gare) {
        this.gare = gare;
    }
    
}
