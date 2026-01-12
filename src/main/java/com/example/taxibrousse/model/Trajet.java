package com.example.taxibrousse.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "trajet")
public class Trajet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String ville_depart;
    private String ville_arrivee;

    @Column(precision = 5, scale = 2)
    private BigDecimal distance_km;

    @Column(precision = 15, scale = 2)
    private BigDecimal prix;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getVille_depart() {
        return ville_depart;
    }

    public void setVille_depart(String ville_depart) {
        this.ville_depart = ville_depart;
    }

    public String getVille_arrivee() {
        return ville_arrivee;
    }

    public void setVille_arrivee(String ville_arrivee) {
        this.ville_arrivee = ville_arrivee;
    }

    public BigDecimal getDistance_km() {
        return distance_km;
    }

    public void setDistance_km(BigDecimal distance_km) {
        this.distance_km = distance_km;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }

    // getters & setters
}
