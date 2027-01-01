package com.fsk.org.voituresservice.service;

import com.fsk.org.voituresservice.entities.Voiture;

import java.util.List;

public interface VoituresServices {
    Voiture save(Voiture voiture);
    Voiture getVoiture(Long id);
    List<Voiture> ListVoiture();
    void Delete(Long id);
}
