package com.loc.location.service;

import com.loc.location.entites.Location;
import com.loc.location.model.Client;
import com.loc.location.model.Reservation;
import com.loc.location.model.Voiture;

import java.util.List;

public interface LocationService {
    Location save(Location location);
    Location findById(Long id);
    List<Location> findAll();
    void deleteById(Long id);
    Reservation findReservationById(Long id);
    Voiture findVoitureById(Long id);
    Client findBClientById(Long id);
}
