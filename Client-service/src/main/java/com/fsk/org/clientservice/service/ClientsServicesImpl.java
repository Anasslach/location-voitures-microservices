package com.fsk.org.clientservice.service;




import com.fsk.org.clientservice.entities.Client;
import com.fsk.org.clientservice.repositories.ClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service @AllArgsConstructor
public class ClientsServicesImpl implements ClientsServices {
    private ClientRepository clientRepository;
    @Override
    public Client save(Client client){
        return  clientRepository.save(client);
    }
    @Override
    public Client findById(Long id){
        return clientRepository.findById(id).orElse(null);
    }
    @Override
    public List<Client> findAll(){

        return clientRepository.findAll();
    }
    @Override
    public void deleteById(Long id){
        clientRepository.deleteById(id);
    }


}
