package com.loc.location.service;
import com.loc.location.model.Reservation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "RESERVATION-VOITURE")

public interface ReservationRestClient {
    @GetMapping(path = "/reservations/getdto/{id}")
    Reservation getReservationDto(@PathVariable Long id);
}
