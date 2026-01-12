package com.example.taxibrousse.service;

import com.example.taxibrousse.model.Gare;
import com.example.taxibrousse.repository.GareRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GareService {

    private final GareRepository gareRepository;

    public GareService(GareRepository gareRepository) {
        this.gareRepository = gareRepository;
    }

    public List<Gare> findAll() {
        return gareRepository.findAll();
    }

    public Gare findById(Integer id) {
        return gareRepository.findById(id).orElse(null);
    }

    public void save(Gare gare) {
        gareRepository.save(gare);
    }

    public void delete(Integer id) {
        gareRepository.deleteById(id);
    }
}
