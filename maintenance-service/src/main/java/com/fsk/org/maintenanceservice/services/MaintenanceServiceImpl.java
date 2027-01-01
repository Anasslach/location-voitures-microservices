package com.fsk.org.maintenanceservice.services;

import com.fsk.org.maintenanceservice.dao.MaintenanceRepository;
import com.fsk.org.maintenanceservice.entities.Maintenance;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service @AllArgsConstructor
public class MaintenanceServiceImpl implements MaintenanceService{
    private MaintenanceRepository repository;
    @Override
    public Maintenance save(Maintenance maintenance) {
        return repository.save(maintenance);
    }

    @Override
    public Maintenance findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Maintenance> findAll() {
        return repository.findAll();
    }

    @Override
    public void deleteById(Long id) {
          repository.deleteById(id);
    }
}
