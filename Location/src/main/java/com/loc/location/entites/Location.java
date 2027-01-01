package com.loc.location.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToOne
    private ReservationL reservationL;
    private double montant;

    @Override
    public String toString() {
        return "Location{" +
                "id=" + id +
                ", reservationL=" + reservationL +
                ", montant=" + montant +
                '}';
    }
}
