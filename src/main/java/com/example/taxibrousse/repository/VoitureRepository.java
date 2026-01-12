package com.example.taxibrousse.repository;

import com.example.taxibrousse.model.Voiture;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoitureRepository extends JpaRepository<Voiture, Integer> {
}
