package org.ironhack.lab_jpa.config;

import org.ironhack.lab_jpa.entity.Customer;
import org.ironhack.lab_jpa.entity.Flight;
import org.ironhack.lab_jpa.entity.FlightBooking;
import org.ironhack.lab_jpa.enum1.CustomerStatus;
import org.ironhack.lab_jpa.repository.CustomerRepository;
import org.ironhack.lab_jpa.repository.FlightBookingRepository;
import org.ironhack.lab_jpa.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(CustomerRepository customerRepo,
                               FlightRepository flightRepo,
                               FlightBookingRepository bookingRepo) {
        return args -> {

            Customer c1 = new Customer("John Doe", CustomerStatus.GOLD, 500000);
            Customer c2 = new Customer("Jane Smith", CustomerStatus.SILVER, 300000);
            Customer c3 = new Customer("Michael Brown", CustomerStatus.NONE, 200000);

            customerRepo.save(c1);
            customerRepo.save(c2);
            customerRepo.save(c3);

            Flight f1 = new Flight("AA101", "Boeing 737", 150, 1000);
            Flight f2 = new Flight("BA202", "Airbus A320", 180, 2000);
            Flight f3 = new Flight("LH303", "Boeing 777", 250, 3500);

            flightRepo.save(f1);
            flightRepo.save(f2);
            flightRepo.save(f3);

            FlightBooking b1 = new FlightBooking(c1.getId(), f1.getId());
            FlightBooking b2 = new FlightBooking(c2.getId(), f2.getId());
            FlightBooking b3 = new FlightBooking(c3.getId(), f3.getId());

            bookingRepo.save(b1);
            bookingRepo.save(b2);
            bookingRepo.save(b3);
        };
    }

}
