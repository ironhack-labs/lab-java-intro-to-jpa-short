package com.ironhack.labjavaintrotojpashort.repository;

import com.ironhack.labjavaintrotojpashort.entity.Customer;
import com.ironhack.labjavaintrotojpashort.entity.Flight;
import com.ironhack.labjavaintrotojpashort.entity.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightBookingRepository extends JpaRepository<FlightBooking, Integer> {

    List<FlightBooking> findByCustomer(Customer customer);

    List<FlightBooking> findByCustomerCustomerId(Integer customerId);

    List<FlightBooking> findByFlight(Flight flight);
}
