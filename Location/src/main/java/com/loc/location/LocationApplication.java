package com.loc.location;

import com.loc.location.dao.LocationRepository;
import com.loc.location.dao.ReservationLRepository;
import com.loc.location.entites.Location;
import com.loc.location.entites.ReservationL;
import com.loc.location.model.Reservation;
import com.loc.location.service.LocationService;
import com.loc.location.service.LocationServiceImp;
import com.loc.location.service.ReservationRestClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
@EnableFeignClients
@SpringBootApplication
public class LocationApplication {

    public static void main(String[] args) {
        SpringApplication.run(LocationApplication.class, args);
    }
    @Bean
    CommandLineRunner start(LocationService service, ReservationRestClient reservationRestClient,
                            ReservationLRepository repository)
    {
        return args -> {
            Reservation reservation=new Reservation();
            Reservation reservation1= reservationRestClient.getReservationDto(1L);
            reservation.setId(reservation1.getId());
            reservation.setDate_reservation(reservation1.getDate_reservation());
            reservation.setDate_debut(reservation1.getDate_debut());
            reservation.setDate_fin(reservation1.getDate_fin());
            reservation.setIdClient(reservation1.getIdClient());
            reservation.setIdVoiture(reservation1.getIdVoiture());

            ReservationL reservationL=new ReservationL(null,reservation.getId(),reservation);
            repository.save(reservationL);

          Location location=  service.save(new Location(1, reservationL, 200));
           System.out.println(location.toString());
            System.out.println(reservation.toString());
            /*service.save(new Location(2, null, 399));
            service.save(new Location(3, null, 9000));
*/

        };
    }
}
