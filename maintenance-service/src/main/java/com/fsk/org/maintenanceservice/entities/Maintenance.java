package com.fsk.org.maintenanceservice.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fsk.org.maintenanceservice.enums.TypeEntretien;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity @Data @NoArgsConstructor @AllArgsConstructor
public class Maintenance {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descripetion;
    @Enumerated(EnumType.STRING)
    private TypeEntretien typeEntretien;
    private double cout;
    @ManyToOne
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private VoitureM voitureM;
}
