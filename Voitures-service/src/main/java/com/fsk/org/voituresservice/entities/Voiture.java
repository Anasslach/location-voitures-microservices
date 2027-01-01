package com.fsk.org.voituresservice.entities;


import com.fsk.org.voituresservice.enums.TypeCarburant;
import com.fsk.org.voituresservice.enums.TypeEquipement;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor

public class Voiture {
    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String marque;
    private  String couleur;
    private String matricule;
    private  int nbPlaces;
    private String model;
    private String puissanceMoteur;
    private double prixAchat;
    @Temporal(TemporalType.DATE)
    private Date dateMiseCirculation;
    private String kilometrage;
    private double prixlocation;
    @Enumerated(EnumType.STRING)
    private TypeCarburant typeCarburant;
    @Enumerated(EnumType.STRING)
    private List<TypeEquipement> typeEquipementList;

}
