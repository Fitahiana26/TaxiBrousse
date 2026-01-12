package com.example.taxibrousse.repository;

import com.example.taxibrousse.model.Places;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PlacesRepository extends JpaRepository<Places, Integer> {
    List<Places> findByVoitureId(Integer voitureId);
}
