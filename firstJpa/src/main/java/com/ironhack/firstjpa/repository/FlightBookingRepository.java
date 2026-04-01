package com.ironhack.firstjpa.repository;

import com.ironhack.firstjpa.entity.Customer;
import com.ironhack.firstjpa.entity.Flight;
import com.ironhack.firstjpa.entity.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightBookingRepository extends JpaRepository<FlightBooking,Integer>
{
    List<FlightBooking> findByCustomerId(int customerId);
    List<FlightBooking> findByFlightId(int flightId);
}
