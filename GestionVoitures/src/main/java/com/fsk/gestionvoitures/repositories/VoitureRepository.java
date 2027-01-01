package com.fsk.gestionvoitures.repositories;
import com.fsk.gestionvoitures.entities.Voiture;
import org.springframework.boot.SpringApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoitureRepository extends JpaRepository<Voiture,Long>{
}
