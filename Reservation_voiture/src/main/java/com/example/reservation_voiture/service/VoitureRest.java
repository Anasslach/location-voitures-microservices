package com.example.reservation_voiture.service;

import com.example.reservation_voiture.model.Voiture;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "VOITURES-SERVICE")
public interface VoitureRest {
    @GetMapping(path= "voitures/{id}")
     Voiture getVoiture(@PathVariable Long id);

}
