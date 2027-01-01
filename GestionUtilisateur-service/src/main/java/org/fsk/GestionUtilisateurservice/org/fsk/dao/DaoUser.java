package org.fsk.GestionUtilisateurservice.org.fsk.dao;

import org.fsk.GestionUtilisateurservice.org.fsk.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DaoUser extends JpaRepository<Utilisateur,Long> {

}
