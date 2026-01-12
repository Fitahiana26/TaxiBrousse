package com.example.taxibrousse.service;

import com.example.taxibrousse.model.Voiture;
import com.example.taxibrousse.repository.VoitureRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoitureService {

    private final VoitureRepository voitureRepository;

    public VoitureService(VoitureRepository voitureRepository) {
        this.voitureRepository = voitureRepository;
    }

    public List<Voiture> findAll() {
        return voitureRepository.findAll();
    }

    public Voiture findById(Integer id) {
        return voitureRepository.findById(id).orElse(null);
    }

    public void save(Voiture voiture) {
        voitureRepository.save(voiture);
    }

    public void delete(Integer id) {
        voitureRepository.deleteById(id);
    }
}
