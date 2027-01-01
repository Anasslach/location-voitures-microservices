package com.fsk.org.maintenanceservice.services;

import com.fsk.org.maintenanceservice.model.Voiture;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "VOITURES-SERVICE")
public interface VoitureRestClient {
    @GetMapping(path = "/voitures/{id}")
    Voiture getVoiture(@PathVariable Long id);
}
