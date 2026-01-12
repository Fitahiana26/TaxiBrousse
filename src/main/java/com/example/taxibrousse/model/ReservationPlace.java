package com.example.taxibrousse.model;
import jakarta.persistence.*;

@Entity
@Table(name = "reservation_place")
@IdClass(ReservationPlaceId.class)
public class ReservationPlace {

    // 🔑 FK vers PLACES
    @Id
    @ManyToOne
    @JoinColumn(name = "id")
    private Places places;

    // 🔑 FK vers RESERVATION
    @Id
    @ManyToOne
    @JoinColumn(name = "id_1")
    private Reservation reservation;

    public ReservationPlace() {}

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
