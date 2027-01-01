package com.fsk.org.maintenanceservice.services;

import com.fsk.org.maintenanceservice.entities.Maintenance;

import java.util.List;

public interface MaintenanceService {
    Maintenance save(Maintenance maintenance);
    Maintenance findById(Long id);
    List<Maintenance> findAll();
    void deleteById(Long id);
}
