package com.fsk.org.maintenanceservice.entities;

import com.fsk.org.maintenanceservice.model.Voiture;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
@Entity @Data @NoArgsConstructor @AllArgsConstructor
public class VoitureM {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long idvoiture;
    @Transient
    private Voiture voiture;
    @OneToMany(mappedBy = "voitureM")
    List<Maintenance> maintenanceList;
}
