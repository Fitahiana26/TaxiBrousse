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
            List<Integer> placeIds
    ) {

        // 1️⃣ Charger le client
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));

        // 2️⃣ Charger le voyage
        Voyage voyage = voyageRepository.findById(voyageId)
                .orElseThrow(() -> new RuntimeException("Voyage introuvable"));

        // 3️⃣ Créer la réservation
        Reservation reservation = new Reservation();
        reservation.setClient(client);
        reservation.setVoyage(voyage);
        reservation.setDateReservation(LocalDate.now());

        reservationRepository.save(reservation);

        // 4️⃣ Réserver les places
        for (Integer placeId : placeIds) {

            Places place = placesRepository.findById(placeId)
                    .orElseThrow(() -> new RuntimeException("Place introuvable"));

            // 🔒 Vérifier si la place est déjà réservée pour ce voyage
            boolean dejaReservee =
                    reservationPlaceRepository.existsByReservation_Voyage_IdAndPlaces_Id(
                            voyageId, placeId
                    );

            if (dejaReservee) {
                throw new RuntimeException(
                        "Place déjà réservée : " + place.getNumero_place()
                );
            }

            // 5️⃣ Lier réservation ↔ place
            ReservationPlace reservationPlace = new ReservationPlace();
            reservationPlace.setReservation(reservation);
            reservationPlace.setPlaces(place);

            reservationPlaceRepository.save(reservationPlace);
        }

        return reservation;
    }

    // =========================
    // PLACES OCCUPÉES PAR VOYAGE
    // =========================
    public List<ReservationPlace> placesOccupees(Integer voyageId) {
        return reservationPlaceRepository.findByReservation_Voyage_Id(voyageId);
    }

    // =========================
    // CRUD BASIQUE
    // =========================
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    public Reservation findById(Integer id) {
        return reservationRepository.findById(id).orElse(null);
    }
}
