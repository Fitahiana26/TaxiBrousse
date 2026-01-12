 package com.example.taxibrousse.service;

import com.example.taxibrousse.model.Trajet;
import com.example.taxibrousse.repository.TrajetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrajetService {

    private final TrajetRepository trajetRepository;

    public TrajetService(TrajetRepository trajetRepository) {
        this.trajetRepository = trajetRepository;
    }

    public List<Trajet> findAll() {
        return trajetRepository.findAll();
    }

    public Trajet findById(Integer id) {
        return trajetRepository.findById(id).orElse(null);
    }

    public void save(Trajet trajet) {
        trajetRepository.save(trajet);
    }

    public void delete(Integer id) {
        trajetRepository.deleteById(id);
    }
}