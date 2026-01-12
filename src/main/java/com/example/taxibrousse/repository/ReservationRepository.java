package com.example.taxibrousse.repository;

import com.example.taxibrousse.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
}
