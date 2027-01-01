package com.fsk.gestionvoitures;

import com.fsk.gestionvoitures.entities.Voiture;
import com.fsk.gestionvoitures.enums.TypeCarburant;
import com.fsk.gestionvoitures.repositories.VoitureRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.Date;

@SpringBootApplication
public class GestionVoituresApplication {

    public static void main(String[] args) {

        SpringApplication.run(GestionVoituresApplication.class, args);
    }
    @Bean
    CommandLineRunner start(VoitureRepository compteRepository){
        return args ->{
            compteRepository.save(new Voiture(null,"tt","cc","mt",4,"V5","5678",8765,new Date(),"876",599,TypeCarburant.DIESEL,new ArrayList<>()) );

            compteRepository.findAll().forEach(vt->{
                System.out.println(vt.getPuissanceMoteur());
                System.out.println(vt.getPrixAchat());
            });
        };
    }


}



