package com.example.reservation_voiture;

import com.example.reservation_voiture.dao.ReservationRepository;
import com.example.reservation_voiture.dao.VoitureRRepository;
import com.example.reservation_voiture.entities.ClientR;
import com.example.reservation_voiture.entities.Reservation;
import com.example.reservation_voiture.entities.VoitureR;
import com.example.reservation_voiture.model.Client;
import com.example.reservation_voiture.model.Voiture;
import com.example.reservation_voiture.service.ClientRest;
import com.example.reservation_voiture.service.ReservationService;
import com.example.reservation_voiture.service.VoitureRest;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@SpringBootApplication
@EnableFeignClients
public class ReservationVoitureApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReservationVoitureApplication.class, args);
    }
    @Bean
    CommandLineRunner star(ReservationService reservationService, VoitureRest voitureRest,
                           ClientRest clientRest, VoitureRRepository voitureRRepository){
        return  args -> {
            Voiture voiture=voitureRest.getVoiture(1L);
            Client client=clientRest.getClient(1L);
            ClientR clientR =new ClientR();
            clientR.setIdClient(client.getId());
            VoitureR voitureR=new VoitureR(null,voiture.getId(),new ArrayList<>(),voiture);


            List<Reservation> ltr=new ArrayList<>();
            ltr.add(new Reservation(null,new Date(),new Date(),new Date(),voitureR,clientR));
            voitureR.setReservation(ltr);

            VoitureR save = voitureRRepository.save(voitureR);
          Reservation r=  new Reservation(null,new Date(),new Date(),new Date(), voitureR,clientR);
          Reservation sr=  reservationService.save(r);
            System.out.println(client);
            System.out.println(voiture);
            System.out.println(sr.getId()+"----"+sr.getClientR().toString()+"----"+sr.getVoitureR().getId());
        };
    }

}
