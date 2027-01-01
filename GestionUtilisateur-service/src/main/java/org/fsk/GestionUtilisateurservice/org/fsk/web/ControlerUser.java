package org.fsk.GestionUtilisateurservice.org.fsk.web;

import lombok.AllArgsConstructor;
import org.fsk.GestionUtilisateurservice.org.fsk.dto.UtilisateurDTO;
import org.fsk.GestionUtilisateurservice.org.fsk.service.ServiceUsers;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @AllArgsConstructor
@RequestMapping("/users")
public class ControlerUser {

    private ServiceUsers serviceUsers;

     @GetMapping("/users")
     public    List<UtilisateurDTO> getUsers()
        {
            return serviceUsers.findAll();
        }

        @GetMapping("/user/{id}")
public     UtilisateurDTO getUser(@PathVariable Long id)
        {
            return serviceUsers.finduserByid(id);
        }
        @PostMapping("/user")
  public   UtilisateurDTO saveUser(@RequestBody UtilisateurDTO dto)
        {
           return serviceUsers.save(dto);
        }
        @PostMapping("/user")
  public   UtilisateurDTO updateUser(@RequestBody UtilisateurDTO dto)
        {
            return serviceUsers.update(dto);
        }
        @GetMapping("users/delete/{id}")
    void deleteUser(@PathVariable Long id)
        {
            serviceUsers.delete(id);
        }

}
