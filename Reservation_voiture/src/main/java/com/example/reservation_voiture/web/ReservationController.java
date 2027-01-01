package com.example.reservation_voiture.web;

import com.example.reservation_voiture.dto.ReservationDto;
import com.example.reservation_voiture.entities.Reservation;
import com.example.reservation_voiture.service.ReservationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @AllArgsConstructor
@RequestMapping("/reservations")
public class ReservationController {

    private ReservationService reservationService;
    @PostMapping("/add")
    public Reservation add(@RequestBody Reservation reservation){return reservationService.save(reservation);}

    @GetMapping("/{id}")
    public Reservation getReservation(@PathVariable Long id){return reservationService.findById(id);}

    @GetMapping("/getdto/{id}")
    public ReservationDto getReservationDto(@PathVariable Long id){ return reservationService.findReservationDtoById(id);}

    @GetMapping("/getall")
    public List<Reservation> getAll(){return reservationService.findAll();}

    @PutMapping("/updateService")
    public Reservation update(@RequestBody Reservation reservation){return reservationService.save(reservation);}

    @DeleteMapping("deletReservation/{id}")
    public void delete(@PathVariable Long id){reservationService.deletById(id);}




}
