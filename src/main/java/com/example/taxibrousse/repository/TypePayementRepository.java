package com.example.taxibrousse.repository;

import com.example.taxibrousse.model.TypePayement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TypePayementRepository extends JpaRepository<TypePayement, Integer> {
}
