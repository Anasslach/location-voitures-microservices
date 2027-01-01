package com.example.reservation_voiture.dao;

import com.example.reservation_voiture.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


public interface ReservationRepository extends JpaRepository<Reservation,Long> {
}
