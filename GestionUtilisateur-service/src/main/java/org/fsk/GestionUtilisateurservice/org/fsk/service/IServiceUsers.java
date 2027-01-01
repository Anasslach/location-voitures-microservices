package org.fsk.GestionUtilisateurservice.org.fsk.service;

import org.fsk.GestionUtilisateurservice.org.fsk.dto.UtilisateurDTO;
import org.fsk.GestionUtilisateurservice.org.fsk.model.Utilisateur;

import java.util.List;

public interface IServiceUsers {

    UtilisateurDTO save(UtilisateurDTO utilisateurDTO);
    UtilisateurDTO finduserByid(Long id);

    List<UtilisateurDTO> findAll();
    UtilisateurDTO update(UtilisateurDTO utilisateurDTO);
    void delete(Long id);
    UtilisateurDTO UsersToDTO(Utilisateur utilisateur);
    Utilisateur DtoToUser(UtilisateurDTO dto);
    List<UtilisateurDTO> ListUsersToDTO(List<Utilisateur> utilisateurList);
    List<Utilisateur> ListDtoToUsers(List<UtilisateurDTO> dtoList);
}
