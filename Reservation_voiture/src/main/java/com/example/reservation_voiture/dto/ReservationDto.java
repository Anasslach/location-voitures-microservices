package com.example.reservation_voiture.dto;

import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data @AllArgsConstructor @NoArgsConstructor
public class ReservationDto {
    private Long id;
    private Long idVoiture;
    private Long idClient;

    private Date date_reservation;
    private Date date_debut;

    private Date date_fin;
}
