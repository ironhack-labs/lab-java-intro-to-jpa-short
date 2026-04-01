package com.jpa.demo;

import com.jpa.demo.Entity.*;
import com.jpa.demo.Repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner runTest(CustomerRepository customerRepo,
                                     FlightRepository flightRepo,
                                     FlightBookingRepository bookingRepo) {
        return args -> {
            System.out.println("--- 🚀 STARTING DATABASE SEEDING ---");


            Customer c1 = customerRepo.save(new Customer("Agshin", CustomerStatus.GOLD, 15000));
            Customer c2 = customerRepo.save(new Customer("Anar", CustomerStatus.SILVER, 5000));
            Customer c3 = customerRepo.save(new Customer("Leyla", CustomerStatus.NONE, 0));

            Flight f1 = flightRepo.save(new Flight("J2-123", "Airbus A320", 180, 2500));
            Flight f2 = flightRepo.save(new Flight("AF-444", "Boeing 747", 400, 5000));
            Flight f3 = flightRepo.save(new Flight("TK-199", "Boeing 777", 300, 1200));


            bookingRepo.save(new FlightBooking(c1.getId(), f1.getId()));
            bookingRepo.save(new FlightBooking(c2.getId(), f2.getId()));
            bookingRepo.save(new FlightBooking(c3.getId(), f3.getId()));

            System.out.println("--- ✅ SEEDING COMPLETE ---");


            System.out.println("--- 🔍 TESTING CUSTOM QUERIES ---");

            List<Customer> goldCustomers = customerRepo.findByStatus(CustomerStatus.GOLD);
            System.out.println("Found " + goldCustomers.size() + " GOLD customers.");

            List<FlightBooking> bookingsForAgshin = bookingRepo.findByCustomerId(c1.getId());
            System.out.println("Found " + bookingsForAgshin.size() + " bookings for customer ID " + c1.getId());
        };
    }
}