package com.example.reservation_voiture.service;

import com.example.reservation_voiture.model.Location;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "LOCATION")
public interface LocationResClient {
    @GetMapping("/locations/get/{id}")
    Location getLocation(@PathVariable Long id);
}
