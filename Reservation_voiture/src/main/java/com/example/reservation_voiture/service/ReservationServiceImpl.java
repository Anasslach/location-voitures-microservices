package com.example.reservation_voiture.service;

import com.example.reservation_voiture.dao.ReservationRepository;
import com.example.reservation_voiture.dto.ReservationDto;
import com.example.reservation_voiture.entities.Reservation;
import com.example.reservation_voiture.model.Location;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @AllArgsConstructor
public class ReservationServiceImpl  implements ReservationService{
    private ReservationRepository repository;
   private LocationResClient locationResClient;

    @Override
    public Reservation save(Reservation reservation) {

        return repository.save(reservation);
    }

    @Override
    public Reservation findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Reservation> findAll() {
        return repository.findAll();
    }

    @Override
    public void deletById(Long id) {
 repository.deleteById(id);
    }

    @Override
    public Reservation findReservationById(Long id) {

        Location reservation=locationResClient.getLocation(id);
        return null;
    }

    @Override
    public ReservationDto findReservationDtoById(Long id) {
        Reservation reservation=findById(id);
        ReservationDto reservationDto=new ReservationDto();
        reservationDto.setId(reservation.getId());
        reservationDto.setIdVoiture(reservation.getVoitureR().getIdvoiture());
        reservationDto.setIdClient(reservation.getClientR().getIdClient());
        reservationDto.setDate_reservation(reservation.getDate_reservation());
        reservationDto.setDate_debut(reservation.getDate_debut());
        reservationDto.setDate_fin(reservation.getDate_fin());
        return reservationDto;
    }


}
