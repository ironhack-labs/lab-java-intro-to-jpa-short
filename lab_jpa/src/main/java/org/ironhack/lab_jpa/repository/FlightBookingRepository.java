package org.ironhack.lab_jpa.repository;

import org.ironhack.lab_jpa.entity.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FlightBookingRepository extends JpaRepository<FlightBooking,Long> {

    List<FlightBooking> findByCustomerId(Long customerId);

    List<FlightBooking> findByFlightId( Long flightId);
}
