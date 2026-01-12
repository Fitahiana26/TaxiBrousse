package com.example.taxibrousse.service;

import com.example.taxibrousse.model.Chauffeur;
import com.example.taxibrousse.repository.ChauffeurRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChauffeurService {

    private final ChauffeurRepository chauffeurRepository;

    public ChauffeurService(ChauffeurRepository chauffeurRepository) {
        this.chauffeurRepository = chauffeurRepository;
    }

    public List<Chauffeur> findAll() {
        return chauffeurRepository.findAll();
    }

    public Chauffeur findById(String id) {
        return chauffeurRepository.findById(id).orElse(null);
    }

    public void save(Chauffeur chauffeur) {
        chauffeurRepository.save(chauffeur);
    }

    public void delete(String id) {
        chauffeurRepository.deleteById(id);
    }
}
