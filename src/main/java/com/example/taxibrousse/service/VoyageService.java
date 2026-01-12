package com.example.taxibrousse.service;

import com.example.taxibrousse.model.Voyage;
import com.example.taxibrousse.repository.VoyageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@Transactional
public class VoyageService {

    private final VoyageRepository voyageRepository;

    public VoyageService(VoyageRepository voyageRepository) {
        this.voyageRepository = voyageRepository;
    }

    // =========================
    // LIST
    // =========================
    public List<Voyage> findAll() {
        return voyageRepository.findAll();
    }

    // =========================
    // FIND BY ID
    // =========================
    public Voyage findById(Integer id) {
        return voyageRepository.findById(id).orElse(null);
    }

    // =========================
    // SAVE (LOGIQUE MÉTIER)
    // =========================
    public void save(Voyage voyage) {

        if (voyage.getDateDepart() != null
                && voyage.getHeureDepart() != null
                && voyage.getDureeHeure() != null) {

            LocalDate dateDepart = voyage.getDateDepart();
            LocalTime heureDepart = voyage.getHeureDepart();
            LocalTime duree = voyage.getDureeHeure();

            // Date + heure de départ
            LocalDateTime depart = LocalDateTime.of(dateDepart, heureDepart);

            // Calcul arrivée
            LocalDateTime arrivee = depart
                    .plusHours(duree.getHour())
                    .plusMinutes(duree.getMinute());

            // Mise à jour du voyage
            voyage.setDateArrivee(arrivee.toLocalDate());
        }

        voyageRepository.save(voyage);
    }

    // =========================
    // DELETE
    // =========================
    public void delete(Integer id) {
        voyageRepository.deleteById(id);
    }
}
