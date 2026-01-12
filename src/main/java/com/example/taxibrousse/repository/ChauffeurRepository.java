package com.example.taxibrousse.repository;

import com.example.taxibrousse.model.Chauffeur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChauffeurRepository extends JpaRepository<Chauffeur, String> {
}
