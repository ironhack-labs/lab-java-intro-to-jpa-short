package com.ironhack.firstjpa.repository;

import com.ironhack.firstjpa.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight,Integer> {
    Optional<Flight> findByFlightNumber(String flightNumber);
}
