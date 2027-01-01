package com.loc.location.model;

import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data @AllArgsConstructor @NoArgsConstructor
public class Reservation {
    private Long id;
    private Long idVoiture;
    private Long idClient;

    private Date date_reservation;
    private Date date_debut;

    private Date date_fin;

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", idVoiture=" + idVoiture +
                ", idClient=" + idClient +
                ", date_reservation=" + date_reservation +
                ", date_debut=" + date_debut +
                ", date_fin=" + date_fin +
                '}';
    }
}
