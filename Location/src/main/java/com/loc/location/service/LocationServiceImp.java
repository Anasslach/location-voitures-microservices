package com.loc.location.service;

import com.loc.location.dao.LocationRepository;
import com.loc.location.entites.Location;
import com.loc.location.model.Client;
import com.loc.location.model.Reservation;
import com.loc.location.model.Voiture;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service @AllArgsConstructor
public class LocationServiceImp  implements LocationService{
    private LocationRepository repository;
    private  ReservationRestClient reservationRestClient;
    private VoitureRestClient voitureRestClient;
    private ClientRestClient clientRestClient;
    @Override
    public Location save(Location location) {
        return repository.save(location);
    }

    @Override
    public Location findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Location> findAll() {
        return repository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Reservation findReservationById(Long id) {
        Reservation reservation=new Reservation();
        Reservation reservation1= reservationRestClient.getReservationDto(1L);
        reservation.setId(reservation1.getId());
        reservation.setDate_reservation(reservation1.getDate_reservation());
        reservation.setDate_debut(reservation1.getDate_debut());
        reservation.setDate_fin(reservation1.getDate_fin());
        reservation.setIdClient(reservation1.getIdClient());
        reservation.setIdVoiture(reservation1.getIdVoiture());

        return reservation;
    }

    @Override
    public Voiture findVoitureById(Long id) {

      Voiture voiture= voitureRestClient.findVoitureById(id);
        return voiture;
    }

    @Override
    public Client findBClientById(Long id) {

        Client client=clientRestClient.findClientById(id);
        return client;
    }
}
