package com.example.reservation_voiture.entities;

import com.example.reservation_voiture.model.Location;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity @Data @NoArgsConstructor @AllArgsConstructor
public class LocationR {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private Long idlocation;
@OneToOne
    private Reservation reservation;
@Transient
    private Location location;

    @Override
    public String toString() {
        return "LocationR{" +
                "id=" + id +
                ", idlocation=" + idlocation +
                ", reservation=" + reservation +
                ", location=" + location +
                '}';
    }
}
