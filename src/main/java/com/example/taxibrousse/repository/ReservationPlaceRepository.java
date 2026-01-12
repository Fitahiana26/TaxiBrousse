package com.example.taxibrousse.repository;

import com.example.taxibrousse.model.ReservationPlace;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface ReservationPlaceRepository
        extends JpaRepository<ReservationPlace, Integer> {

    // ✅ pour le paiement (par réservation)
    List<ReservationPlace> findByReservation_Id(Integer reservationId);

    // ✅ pour vérifier occupation globale du voyage
    List<ReservationPlace> findByReservation_Voyage_Id(Integer voyageId);

    // ✅ pour bloquer une place déjà prise
    boolean existsByReservation_Voyage_IdAndPlaces_Id(
            Integer voyageId,
            Integer placeId
    );
}

