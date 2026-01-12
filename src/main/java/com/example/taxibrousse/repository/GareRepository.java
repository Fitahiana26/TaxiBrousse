package com.example.taxibrousse.repository;

import com.example.taxibrousse.model.Gare;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GareRepository extends JpaRepository<Gare, Integer> {
}
