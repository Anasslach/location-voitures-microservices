package com.fsk.org.clientservice.repositories;

import com.fsk.org.clientservice.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ClientRepository extends JpaRepository<Client,Long>{
}
