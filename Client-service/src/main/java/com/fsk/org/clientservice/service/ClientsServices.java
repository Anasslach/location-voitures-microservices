package com.fsk.org.clientservice.service;



import com.fsk.org.clientservice.entities.Client;

import java.util.List;

public interface ClientsServices {
    Client save(Client client);
    Client findById(Long id);
    List<Client> findAll();
    void deleteById(Long id);
}
