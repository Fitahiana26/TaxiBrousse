package com.example.taxibrousse.service;

import com.example.taxibrousse.model.*;
import com.example.taxibrousse.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class PaiementService {

    private final PaiementRepository paiementRepository;
    private final ReservationRepository reservationRepository;
    private final ReservationPlaceRepository reservationPlaceRepository;
    private final TypePayementRepository typePayementRepository;

    public PaiementService(
            PaiementRepository paiementRepository,
            ReservationRepository reservationRepository,
            ReservationPlaceRepository reservationPlaceRepository,
            TypePayementRepository typePayementRepository
    ) {
        this.paiementRepository = paiementRepository;
        this.reservationRepository = reservationRepository;
        this.reservationPlaceRepository = reservationPlaceRepository;
        this.typePayementRepository = typePayementRepository;
    }

    // =========================
    // LOGIQUE MÉTIER PAIEMENT
    // =========================
    public void effectuerPaiement(
            Integer reservationId,
            Integer typePayementId
    ) {

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable"));

        TypePayement typePayement = typePayementRepository.findById(typePayementId)
                .orElseThrow(() -> new RuntimeException("Type de paiement introuvable"));

        // 1️⃣ Nombre de places réservées
        List<ReservationPlace> places = reservationPlaceRepository
                .findByReservation_Id(reservationId);

        int nombrePlaces = places.size();

        if (nombrePlaces == 0) {
            throw new RuntimeException("Aucune place réservée");
        }

        // 2️⃣ Prix du trajet
        BigDecimal prixUnitaire = reservation
                .getVoyage()
                .getTrajet()
                .getPrix();

        // 3️⃣ Calcul montant total
        BigDecimal montantTotal = prixUnitaire
                .multiply(BigDecimal.valueOf(nombrePlaces));

        // 4️⃣ Création paiement
        Paiement paiement = new Paiement();
        paiement.setReservation(reservation);
        paiement.setTypePayement(typePayement);
        paiement.setMontant(montantTotal);
        paiement.setDatePaiement(LocalDateTime.now());

        paiementRepository.save(paiement);
    }
}
