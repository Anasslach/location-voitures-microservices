package com.loc.location.service;

import com.loc.location.model.Voiture;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient
public interface VoitureRestClient {
    @GetMapping("/voitures/{id}")
Voiture findVoitureById(@PathVariable Long id);
}
