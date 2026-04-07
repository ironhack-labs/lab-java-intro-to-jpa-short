package com.example.demo.repository;

import com.example.demo.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Flight entity providing CRUD operations.
 */
@Repository
public interface FlightRepository extends JpaRepository<Flight, Integer> {
    // Some other cusstom queries can be added here
}