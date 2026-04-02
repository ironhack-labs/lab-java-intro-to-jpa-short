package org.ironhack.lab_jpa.repository;

import org.ironhack.lab_jpa.entity.Flight;
import org.ironhack.lab_jpa.entity.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FlightRepository extends JpaRepository<Flight,Long> {

    Optional<Flight> findByAircraft(String aircraft);



}
