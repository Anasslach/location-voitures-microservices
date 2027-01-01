package org.fsk.GestionUtilisateurservice.org.fsk.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;
@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Utilisateur {

    @Id
    private Long id;
    private String nom;
    private String prenom;
    private  String mail;
    private Date datenaissance;
    private String adress;
    @Transient
    private  int age;

    @Enumerated(EnumType.STRING)
    private  List<RolesUser> roleUserList;
}
