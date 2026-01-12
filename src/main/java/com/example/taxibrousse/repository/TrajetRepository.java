package com.example.taxibrousse.repository;

import com.example.taxibrousse.model.Trajet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrajetRepository extends JpaRepository<Trajet, Integer> {
}
