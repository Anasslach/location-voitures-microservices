package com.loc.location.service;

import com.loc.location.model.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient
public interface ClientRestClient {
@GetMapping("/clients/{id}")
    Client findClientById(@PathVariable Long id);
}
