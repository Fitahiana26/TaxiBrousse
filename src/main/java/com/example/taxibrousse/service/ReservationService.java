package com.example.taxibrousse.service;

import com.example.taxibrousse.model.*;
import com.example.taxibrousse.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationPlaceRepository reservationPlaceRepository;
    private final ClientRepository clientRepository;
    private final VoyageRepository voyageRepository;
    private final PlacesRepository placesRepository;

    public ReservationService(
            ReservationRepository reservationRepository,
            ReservationPlaceRepository reservationPlaceRepository,
            ClientRepository clientRepository,
            VoyageRepository voyageRepository,
            PlacesRepository placesRepository
    ) {
        this.reservationRepository = reservationRepository;
        this.reservationPlaceRepository = reservationPlaceRepository;
        this.clientRepository = clientRepository;
        this.voyageRepository = voyageRepository;
        this.placesRepository = placesRepository;
    }

    // =========================
    // CRÉER UNE RÉSERVATION
    // =========================
    public Reservation creerReservation(
            Integer clientId,
            Integer voyageId,
            List<Integer> placesIds
    ) {

        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));

        Voyage voyage = voyageRepository.findById(voyageId)
                .orElseThrow(() -> new RuntimeException("Voyage introuvable"));

        // 1️⃣ créer la réservation
        Reservation reservation = new Reservation();
        reservation.setClient(client);
        reservation.setVoyage(voyage);
        reservation.setDateReservation(LocalDate.now());

        reservationRepository.save(reservation);

        // 2️⃣ lier les places
        for (Integer placeId : placesIds) {

            Places place = placesRepository.findById(placeId)
                    .orElseThrow(() -> new RuntimeException("Place introuvable"));

            // 🔒 Vérifier disponibilité
            boolean dejaReservee = reservationPlaceRepository
                    .findByReservation_Voyage_Id(voyageId)
                    .stream()
                    .anyMatch(rp -> rp.getPlaces().getId().equals(placeId));

            if (dejaReservee) {
                throw new RuntimeException("Place déjà réservée : " + place.getNumero_place());
            }

            ReservationPlace rp = new ReservationPlace();
            rp.setReservation(reservation);
            rp.setPlaces(place);

            reservationPlaceRepository.save(rp);
        }

        return reservation;
    }

    // =========================
    // PLACES DÉJÀ RÉSERVÉES
    // =========================
    public List<ReservationPlace> placesOccupees(Integer voyageId) {
        return reservationPlaceRepository.findByReservation_Voyage_Id(voyageId);
    }
}
