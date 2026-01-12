package com.example.taxibrousse.model;
import jakarta.persistence.*;
@Entity
@Table(name = "reservation_place")
public class ReservationPlace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @ManyToOne
    @JoinColumn(name = "place_id", nullable = false)
    private Places places;

    // constructeurs
    public ReservationPlace() {}

    public ReservationPlace(Reservation reservation, Places place) {
        this.reservation = reservation;
        this.places = place;
    }
    
    public Places getPlaces() {
        return places;
    }

    public void setPlaces(Places places) {
        this.places = places;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }
}
