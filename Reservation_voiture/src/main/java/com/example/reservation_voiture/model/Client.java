package com.example.reservation_voiture.model;


import com.example.reservation_voiture.enums.TypeCivilite;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;


@Data @NoArgsConstructor @AllArgsConstructor

public class Client {
    private Long id;
    private String nom;
    private String prenom;
    @Temporal(TemporalType.DATE)
    private Date dateNais;
    private String lieuNais;

    @Enumerated(EnumType.STRING)
    private TypeCivilite typeCivilite ;
    private String nationalite;

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", dateNais=" + dateNais +
                ", lieuNais='" + lieuNais + '\'' +
                ", typeCivilite=" + typeCivilite +
                ", nationalite='" + nationalite + '\'' +
                '}';
    }
}
