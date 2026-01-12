package com.example.taxibrousse.repository;

import com.example.taxibrousse.model.ReservationPlace;
import com.example.taxibrousse.model.ReservationPlaceId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationPlaceRepository
        extends JpaRepository<ReservationPlace, ReservationPlaceId> {

    // places déjà réservées pour un voyage
    List<ReservationPlace> findByReservation_Voyage_Id(Integer voyageId);
}
