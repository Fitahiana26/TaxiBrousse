package com.example.taxibrousse.repository;

import com.example.taxibrousse.model.Voyage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoyageRepository extends JpaRepository<Voyage, Integer> {
}
