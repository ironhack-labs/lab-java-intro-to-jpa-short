package com.ironhack.repository;

import com.ironhack.entity.Customer;
import com.ironhack.entity.Flight;
import com.ironhack.entity.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightBookingRepository  extends JpaRepository<FlightBooking, Long> {

    List<FlightBooking> findByCustomerId(Customer customerId);

    List<FlightBooking> findByFlightId(Flight flightId);

}
