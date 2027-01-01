package com.fsk.org.clientservice.entities;


import com.fsk.org.clientservice.enums.TypeCivilite;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor

public class Client {
    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    @Temporal(TemporalType.DATE)
    private Date dateNais;
    private String lieuNais;

    @Enumerated(EnumType.STRING)
    private TypeCivilite typeCivilite ;
    private String nationalite;

}
