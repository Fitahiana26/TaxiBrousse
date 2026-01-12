package com.example.taxibrousse.service;
import com.example.taxibrousse.model.TypePayement;
import com.example.taxibrousse.repository.TypePayementRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TypePayementService {

    private final TypePayementRepository repository;

    public TypePayementService(TypePayementRepository repository) {
        this.repository = repository;
    }

    public List<TypePayement> findAll() {
        return repository.findAll();
    }
}

