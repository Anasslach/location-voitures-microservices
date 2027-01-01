package com.fsk.org.voituresservice.service;



import com.fsk.org.voituresservice.entities.Voiture;
import com.fsk.org.voituresservice.repositories.VoitureRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service @AllArgsConstructor
public class VoituresServicesImpl implements VoituresServices {
    private VoitureRepository voitureRepository;
    @Override
    public Voiture save(Voiture voiture){
        return  voitureRepository.save(voiture);
    }
    @Override
    public Voiture getVoiture(Long id){
        return voitureRepository.findById(id).orElse(null);
    }
    @Override
    public List<Voiture> ListVoiture(){

        return voitureRepository.findAll();
    }
    @Override
    public void Delete(Long id){
        voitureRepository.deleteById(id);
    }


}
