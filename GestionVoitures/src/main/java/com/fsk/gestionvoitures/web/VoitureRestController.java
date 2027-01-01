package com.fsk.gestionvoitures.web;

import com.fsk.gestionvoitures.entities.Voiture;
import com.fsk.gestionvoitures.repositories.VoitureRepository;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;


import java.util.List;
@RestController
@RequestMapping("/voitures")
public class VoitureRestController {
private VoitureRepository voitureRepository;
public VoitureRestController(VoitureRepository voitureRepository){
    this.voitureRepository=voitureRepository;
}
    @GetMapping()
    public List<Voiture> ListVoiture(){
        return voitureRepository.findAll();
    }
    @GetMapping(path= "/voitures/{id}")
    public Voiture getVoiture(@PathVariable(name="id") Long id){
        return voitureRepository.findById(id).get();
    }
    @PostMapping(path = "/voitures")
    public Voiture save(@RequestBody Voiture voiture){
    return voitureRepository.save(voiture);
    }
    @PutMapping(path = "/voitures/{id}")
    public Voiture Update(@PathVariable Long id, @RequestBody Voiture voiture){
        voiture.setId(id);
        return voitureRepository.save(voiture);
    }
    @DeleteMapping(path = "/voitures/{id}")
    public void Dalete(@PathVariable Long id){

         voitureRepository.deleteById(id);
    }



}
