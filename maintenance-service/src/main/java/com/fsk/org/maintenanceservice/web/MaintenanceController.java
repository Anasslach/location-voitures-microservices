package com.fsk.org.maintenanceservice.web;

import com.fsk.org.maintenanceservice.entities.Maintenance;
import com.fsk.org.maintenanceservice.services.MaintenanceService;
import com.fsk.org.maintenanceservice.services.MaintenanceServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController @AllArgsConstructor
@RequestMapping("/entretiens")
public class MaintenanceController {
    private MaintenanceService maintenanceService;


    @PostMapping("/add")
    public Maintenance add(@RequestBody Maintenance maintenance){
        return maintenanceService.save(maintenance);
    }
    @GetMapping("get/{id}")
    public Maintenance getEntretien(@PathVariable Long id){
        return maintenanceService.findById(id);
    }
    @GetMapping("/" )
    public List<Maintenance>getall(){
        return maintenanceService.findAll();
    }
    @PutMapping("/update")
    public Maintenance update(@RequestBody Maintenance maintenance)
    {
        return maintenanceService.save(maintenance);
    }
    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable Long id)
    {
        maintenanceService.deleteById(id);
    }


}
