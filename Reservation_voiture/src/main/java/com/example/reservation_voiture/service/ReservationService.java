package com.example.reservation_voiture.service;

import com.example.reservation_voiture.dto.ReservationDto;
import com.example.reservation_voiture.entities.Reservation;

import java.util.List;

public interface ReservationService {
    Reservation save (Reservation reservation);
    Reservation findById (Long id);
    List<Reservation> findAll();
    void deletById(Long id);
    Reservation findReservationById(Long id);
    ReservationDto findReservationDtoById(Long id);
}
