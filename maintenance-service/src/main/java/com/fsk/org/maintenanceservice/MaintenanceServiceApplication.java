package com.fsk.org.maintenanceservice;

import com.fsk.org.maintenanceservice.dao.VoitureMRepository;
import com.fsk.org.maintenanceservice.entities.Maintenance;
import com.fsk.org.maintenanceservice.entities.VoitureM;
import com.fsk.org.maintenanceservice.enums.TypeEntretien;
import com.fsk.org.maintenanceservice.model.Voiture;
import com.fsk.org.maintenanceservice.services.MaintenanceService;
import com.fsk.org.maintenanceservice.services.VoitureRestClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;


@SpringBootApplication
@EnableFeignClients
public class MaintenanceServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(MaintenanceServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(MaintenanceService service, VoitureRestClient voitureRestClient,
                            VoitureMRepository voitureMRepository)
    {
        return args -> {

            Voiture voiture=voitureRestClient.getVoiture(1L);
            VoitureM voitureM=new VoitureM(null,voiture.getId(),voiture,new ArrayList<>());
            Maintenance maintenance = new Maintenance(null, "changement de pneu", TypeEntretien.PREVENTIF, 4000, voitureM);

                    /*service.save(new Maintenance(null, "changement de pneu", TypeEntretien.PREVENTIF, 4000, voitureM));
            service.save( new Maintenance(null,"changement de phare", TypeEntretien.PREVENTIF,800,voitureM));
            service.save( new Maintenance(null,"changement de rétroviseur", TypeEntretien.CORRECTIF,2000,voitureM));
             */
            List<Maintenance>lm=List.of(new Maintenance(null, "changement de pneu", TypeEntretien.PREVENTIF, 4000, voitureM),
                    new Maintenance(null,"changement de phare", TypeEntretien.PREVENTIF,800,voitureM));

                    voitureM.setMaintenanceList(lm);
                VoitureM v=voitureMRepository.save(voitureM);
                lm.forEach(p->service.save(p));
            System.out.println(voiture);



        };
    }
}
