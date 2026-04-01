package com.example.demo.repository;

import com.example.demo.entity.Customer;
import com.example.demo.entity.Flight;
import com.example.demo.entity.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FlightBookRepository extends JpaRepository<FlightBooking,Integer> {
    FlightBooking findByCustomerAndFlight(Customer customer, Flight flight);
    List<FlightBooking> findByCustomer(Customer customer);
    List<FlightBooking> findByFlight(Flight flight);
}
