package com.example.lab_3_unit3.entity;

import jakarta.persistence.*;
import org.hibernate.Hibernate;
@Entity
@Table (name = "bookings")
public class FlightBooking {
//    bookingId (integer): an auto-generated unique identifier, private member
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int bookingId;
//    customerId (integer): private member
    private int customerId;
//    flightId (integer): private member
    private int flightId;
//    Add an empty constructor to the FlightBooking class for Hibernate to create new instances of the class.
    public FlightBooking(){
    }
//    Add a parameterized constructor to the FlightBooking class that takes customerId and flightId as parameters.
    public FlightBooking(int customerId, int flightId) {
        this.customerId = customerId;
        this.flightId = flightId;
    }

//    Add public getter and setter methods for each variable in the FlightBooking class.

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }

//    Add foreign key constraints in the FlightBooking class to reference the customerId and flightId in the customers
//    and flights tables respectively.
    @ManyToOne
    @JoinColumn (name ="customer_id" )
    private Customer customer;

    @ManyToOne
    @JoinColumn (name = "flight_id")
    private Flight flight;
}
