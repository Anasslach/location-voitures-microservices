package com.loc.location.web;

import com.loc.location.entites.Location;
import com.loc.location.model.Client;
import com.loc.location.model.Voiture;
import com.loc.location.service.LocationService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController @AllArgsConstructor
@RequestMapping("/locations")
public class LocationController  {

    private LocationService locationService;


    @PostMapping("/add")
    public Location add(@RequestBody Location location){
        return locationService.save(location);
    }
    @GetMapping("/{id}")
    public Location getLocation(@PathVariable Long id){
        return locationService.findById(id);
    }

    @GetMapping("/get/voiture/{id}")
    public Voiture getVoiture(@PathVariable Long id){return locationService.findVoitureById(id);}

    @GetMapping("/get/client/{id}")
    public Client getClient(@PathVariable Long id){return  locationService.findBClientById(id);}
    @GetMapping("/all" )
    public List<Location> getall(){
        return locationService.findAll();
    }
    @PutMapping("/update")
    public Location update(@RequestBody Location location)
    {
        return locationService.save(location);
    }
    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable Long id)
    {
        locationService.deleteById(id);
    }


}
