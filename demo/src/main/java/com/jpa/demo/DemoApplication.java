package com.jpa.demo;

import com.jpa.demo.Entity.*;
import com.jpa.demo.Repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner runTest(CustomerRepository customerRepo, FlightRepository flightRepo, FlightBookingRepository bookingRepo) {
        return args -> {
            System.out.println("--- 🚀 STARTING DATABASE TEST ---");

            Customer c = new Customer("Agshin", "GOLD", 15000);
            customerRepo.save(c);

            Flight f = new Flight("J2-123", "Airbus A320", 180, 2500);
            flightRepo.save(f);

            FlightBooking b = new FlightBooking(c, f);
            bookingRepo.save(b);

            System.out.println("--- ✅ TEST COMPLETE: Check MySQL Workbench! ---");
        };
    }
}