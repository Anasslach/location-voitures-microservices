package com.fsk.org.voituresservice.web;
import com.fsk.org.voituresservice.entities.Voiture;
import com.fsk.org.voituresservice.service.VoituresServices;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController @AllArgsConstructor
@RequestMapping("/voitures")
public class VoitureRestController {
private VoituresServices voituresServices;

    @GetMapping( "/")
    public List<Voiture> ListVoiture(){
        return voituresServices.ListVoiture();
    }
    @GetMapping(path= "/{id}")
    public Voiture getVoiture(@PathVariable Long id){
        return voituresServices.getVoiture(id);
    }
    @PostMapping(path = "/")
    public Voiture save(@RequestBody Voiture voiture){
    return voituresServices.save(voiture);
    }
    @PutMapping(path = "/{id}")
    public Voiture Update(@PathVariable Long id, @RequestBody Voiture voiture){
        voiture.setId(id);
        return voituresServices.save(voiture);
    }
    @DeleteMapping(path = "/{id}")
    public void Dalete(@PathVariable Long id){

        voituresServices.Delete(id);
    }



}
