package com.example.reservation_voiture.service;

import com.example.reservation_voiture.model.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "CLIENT-SERVICE")
public interface ClientRest {
    @GetMapping("/clients/{id}")
     Client getClient(@PathVariable Long id);
}
