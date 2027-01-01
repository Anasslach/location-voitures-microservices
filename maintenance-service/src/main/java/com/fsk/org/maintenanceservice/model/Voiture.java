package com.fsk.org.maintenanceservice.model;

import com.fsk.org.maintenanceservice.enums.TypeCarburant;
import com.fsk.org.maintenanceservice.enums.TypeEquipement;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;
@Data @NoArgsConstructor @AllArgsConstructor

public class Voiture {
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

    @Override
    public String toString() {
        return "Voiture{" +
                "id=" + id +
                ", marque='" + marque + '\'' +
                ", couleur='" + couleur + '\'' +
                ", matricule='" + matricule + '\'' +
                ", nbPlaces=" + nbPlaces +
                ", model='" + model + '\'' +
                ", puissanceMoteur='" + puissanceMoteur + '\'' +
                ", prixAchat=" + prixAchat +
                ", dateMiseCirculation=" + dateMiseCirculation +
                ", kilometrage='" + kilometrage + '\'' +
                ", prixlocation=" + prixlocation +
                ", typeCarburant=" + typeCarburant +
                ", typeEquipementList=" + typeEquipementList +
                '}';
    }

    @Enumerated(EnumType.STRING)
   private TypeCarburant typeCarburant;
   @Enumerated(EnumType.STRING)
  private List<TypeEquipement> typeEquipementList;


}
