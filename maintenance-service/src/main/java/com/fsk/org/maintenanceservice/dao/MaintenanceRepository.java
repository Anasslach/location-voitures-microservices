package com.fsk.org.maintenanceservice.dao;

import com.fsk.org.maintenanceservice.entities.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceRepository extends JpaRepository<Maintenance,Long> {

}
