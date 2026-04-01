package com.ironhack.labjavaintrotojpashort.repository;

import com.ironhack.labjavaintrotojpashort.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Integer> {

    Optional<Flight> findByFlightNumber(String flightNumber);

    List<Flight> findByAircraft(String aircraft);
}