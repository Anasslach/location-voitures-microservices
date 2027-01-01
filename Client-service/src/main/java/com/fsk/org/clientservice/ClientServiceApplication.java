package com.fsk.org.clientservice;

import com.fsk.org.clientservice.entities.Client;

import com.fsk.org.clientservice.enums.TypeCivilite;
import com.fsk.org.clientservice.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class ClientServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClientServiceApplication.class, args);
	}


	@Bean
	CommandLineRunner start(ClientRepository clientRepository){
		return args ->{
			clientRepository.save(new Client(null,"outahadate","fatima z",new Date(),"Tetouan", TypeCivilite.Mme,"Marocaine"));

			clientRepository.findAll().forEach(cl->{
				System.out.println(cl.getNom());
				System.out.println(cl.getPrenom());
			});
		};
	}
}
