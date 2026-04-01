package com.example.demo.repository;

import com.example.demo.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Integer> {
    public Optional<Flight> findByFlightNumber(String flightNumber);
    public List<Flight> findByAircraft(String aircraft);
    List<Flight> findByTotalAircraftSeatsGreaterThan(Integer seats);
    List<Flight> findByFlightMileageGreaterThan(Integer mileage);
}
