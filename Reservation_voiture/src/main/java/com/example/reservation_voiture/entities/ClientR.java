package com.example.reservation_voiture.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor
public class ClientR {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
//private Long id;
private  Long idClient;

@JsonProperty(access = JsonProperty.Access.READ_ONLY)
@OneToMany(mappedBy = "clientR")
private List<Reservation> reservationList;


}
