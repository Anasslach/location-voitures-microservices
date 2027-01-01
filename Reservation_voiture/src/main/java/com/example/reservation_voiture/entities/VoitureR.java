package com.example.reservation_voiture.entities;


import com.example.reservation_voiture.model.Voiture;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data @AllArgsConstructor @NoArgsConstructor
@Entity
public class VoitureR {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long idvoiture;

    @OneToMany(mappedBy = "voitureR")
    private List<Reservation> reservation;
@Transient // On apas besoin de stocker cette proprièté dans la bd
    private Voiture voiture;

    @Override
    public String toString() {
        return "VoitureR{" +
                "id=" + id +
                ", idvoiture=" + idvoiture +
                ", reservation=" + reservation +
                ", voiture=" + voiture +
                '}';
    }
}
