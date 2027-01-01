package com.fsk.org.clientservice.web;
import com.fsk.org.clientservice.entities.Client;

import com.fsk.org.clientservice.service.ClientsServices;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController @AllArgsConstructor
@RequestMapping("/clients")
public class ClientRestController {
private ClientsServices clientsServices;

    @GetMapping( "/")
    public List<Client> ListClients(){
        return clientsServices.findAll();
    }
    @GetMapping("/{id}")
    public Client getClient(@PathVariable Long id){
        return clientsServices.findById(id);
    }
    @PostMapping(path = "/")
    public Client save(@RequestBody Client client){
    return clientsServices.save(client);
    }
    @PutMapping(path = "/{id}")
    public Client Update(@PathVariable Long id, @RequestBody Client client){
        client.setId(id);
        return clientsServices.save(client);
    }
    @DeleteMapping(path = "/{id}")
    public void Dalete(@PathVariable Long id){

        clientsServices.deleteById(id);
    }



}
