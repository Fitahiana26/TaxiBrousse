package com.example.taxibrousse.service;

import com.example.taxibrousse.model.Cooperative;
import com.example.taxibrousse.repository.CooperativeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CooperativeService {

    private final CooperativeRepository cooperativeRepository;

    public CooperativeService(CooperativeRepository cooperativeRepository) {
        this.cooperativeRepository = cooperativeRepository;
    }

    public List<Cooperative> findAll() {
        return cooperativeRepository.findAll();
    }

    public Cooperative findById(Integer id) {
        return cooperativeRepository.findById(id).orElse(null);
    }

    public void save(Cooperative cooperative) {
        cooperativeRepository.save(cooperative);
    }

    public void delete(Integer id) {
        cooperativeRepository.deleteById(id);
    }
}
