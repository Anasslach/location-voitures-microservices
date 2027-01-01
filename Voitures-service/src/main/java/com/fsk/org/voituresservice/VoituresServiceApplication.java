package com.fsk.org.voituresservice;

import com.fsk.org.voituresservice.entities.Voiture;
import com.fsk.org.voituresservice.enums.TypeCarburant;
import com.fsk.org.voituresservice.repositories.VoitureRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.Date;

@SpringBootApplication
public class VoituresServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(VoituresServiceApplication.class, args);
	}


	@Bean
	CommandLineRunner start(VoitureRepository voitureRepository){
		return args ->{
			voitureRepository.save(new Voiture(null,"Dacia","bleu","bj",4,"VV","DD",777777,new Date(),"ff",300, TypeCarburant.DIESEL,new ArrayList<>()));

			voitureRepository.findAll().forEach(vt->{
				System.out.println(vt.getPuissanceMoteur());
				System.out.println(vt.getPrixAchat());
			});
		};
	}
}
