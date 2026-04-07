package com.example.demo.repository;

import com.example.demo.model.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for FlightBooking (join table) entity.
 */
@Repository
public interface FlightBookingRepository extends JpaRepository<FlightBooking, Integer> {
    // We can add methods like findByCustomerId or findByFlightId if needed
}