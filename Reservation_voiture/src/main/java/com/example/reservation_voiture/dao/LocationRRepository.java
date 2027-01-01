package com.example.reservation_voiture.dao;

import com.example.reservation_voiture.entities.LocationR;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRRepository extends JpaRepository<LocationR,Long> {
}
