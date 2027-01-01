package com.loc.location.entites;

import com.loc.location.model.Reservation;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor @AllArgsConstructor
public class ReservationL {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id ;
 private Long idreservation;
 @Transient
    private Reservation reservation;

    @Override
    public String toString() {
        return "ReservationL{" +
                "id=" + id +
                ", idreservation=" + idreservation +
                ", reservation=" + reservation +
                '}';
    }
}
