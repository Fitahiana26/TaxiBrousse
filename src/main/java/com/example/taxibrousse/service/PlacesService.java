package com.example.taxibrousse.service;

import com.example.taxibrousse.model.Places;
import com.example.taxibrousse.model.Voyage;
import com.example.taxibrousse.repository.PlacesRepository;
import com.example.taxibrousse.repository.VoyageRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlacesService {

    private final PlacesRepository placesRepository;
    private final VoyageRepository voyageRepository;
    public PlacesService(
            PlacesRepository placesRepository,
            VoyageRepository voyageRepository
    ) {
        this.placesRepository = placesRepository;
        this.voyageRepository = voyageRepository;
    }

    public List<Places> findAll() {
        return placesRepository.findAll();
    }

    public Places findById(Integer id) {
        return placesRepository.findById(id).orElse(null);
    }

    public void save(Places places) {
        placesRepository.save(places);
    }

    public void delete(Integer id) {
        placesRepository.deleteById(id);
    }

      // =========================
    // PLACES PAR VOYAGE
    // =========================
    public List<Places> findByVoyage(Integer voyageId) {

        Voyage voyage = voyageRepository.findById(voyageId)
                .orElseThrow(() -> new RuntimeException("Voyage introuvable"));

        return placesRepository.findByVoitureId(
                voyage.getVoiture().getId()
        );
    }
}
