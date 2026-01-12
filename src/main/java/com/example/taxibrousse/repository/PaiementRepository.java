package com.example.taxibrousse.repository;

import com.example.taxibrousse.model.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaiementRepository extends JpaRepository<Paiement, Integer> {
}
