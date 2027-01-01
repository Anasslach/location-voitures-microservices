package com.fsk.org.voituresservice.repositories;
import com.fsk.org.voituresservice.entities.Voiture;
import org.springframework.data.jpa.repository.JpaRepository;


public interface VoitureRepository extends JpaRepository<Voiture,Long>{
}
