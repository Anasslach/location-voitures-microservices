package org.fsk.GestionUtilisateurservice.org.fsk.service;

import lombok.AllArgsConstructor;
import org.fsk.GestionUtilisateurservice.org.fsk.dao.DaoUser;
import org.fsk.GestionUtilisateurservice.org.fsk.dto.UtilisateurDTO;
import org.fsk.GestionUtilisateurservice.org.fsk.model.Utilisateur;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@AllArgsConstructor
public class ServiceUsers implements IServiceUsers{
    private DaoUser daoUser;
    @Override
    public UtilisateurDTO save(UtilisateurDTO utilisateurDTO) {
        return UsersToDTO(daoUser.save(DtoToUser(utilisateurDTO)));
    }

    @Override
    public UtilisateurDTO finduserByid(Long id) {
        return UsersToDTO(daoUser.findById(id).orElse(null));
    }


    @Override
    public List<UtilisateurDTO> findAll() {
        return ListUsersToDTO(daoUser.findAll());
    }

    @Override
    public UtilisateurDTO update(UtilisateurDTO utilisateurDTO) {
        return UsersToDTO(daoUser.save(DtoToUser(utilisateurDTO)));
    }

    @Override
    public void delete(Long id) {
       daoUser.deleteById(id);
    }

    @Override
    public UtilisateurDTO UsersToDTO(Utilisateur utilisateur) {
        UtilisateurDTO dto=new UtilisateurDTO();
         dto.setId(utilisateur.getId());
         dto.setNom(utilisateur.getNom());
         dto.setPrenom(utilisateur.getPrenom());
         dto.setMail(utilisateur.getMail());

        return dto;
    }

    @Override
    public Utilisateur DtoToUser(UtilisateurDTO dto) {
        Utilisateur utilisateur=new Utilisateur();
        utilisateur.setId(dto.getId());
        utilisateur.setNom(dto.getNom());
        utilisateur.setPrenom(dto.getPrenom());
        utilisateur.setMail(dto.getMail());
        return utilisateur;
    }

    @Override
    public List<UtilisateurDTO> ListUsersToDTO(List<Utilisateur> utilisateurList) {
       List<UtilisateurDTO>dtoList=new ArrayList<>();
       utilisateurList.stream().forEach(user-> {
           dtoList.add(UsersToDTO(user));
       });
        return dtoList;
    }

    @Override
    public List<Utilisateur> ListDtoToUsers(List<UtilisateurDTO> dtoList) {
        List<Utilisateur> ListUsers=new ArrayList<>();
        dtoList.stream().forEach(dtoUser->{
         ListUsers.add(DtoToUser(dtoUser));
        });
        return ListUsers;
    }
}
