package com.example.lab_3_unit3.entity;

import jakarta.persistence.*;
import org.hibernate.Hibernate;
@Entity
@Table(name = "flights")
public class Flight {
//    flightId (integer): an auto-generated unique identifier, private member
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    flightNumber (string): a unique identifier, private member
    @Column (unique = true)
    private String  flightNumber;

//    aircraft (string): private member
    private String aircraft;

//    totalAircraftSeats (integer): private member
    private int totalAircraftSeats;

//    flightMileage (integer): private member
    private int flightMileage;

//    Add an empty constructor to the Flight class for Hibernate to create new instances of the class.
    public Flight(){
    }

//    Add a parameterized constructor to the Flight class that takes flightNumber, aircraft, totalAircraftSeats and
//    flightMileage as parameters.
    public Flight(String flightNumber, String aircraft, int totalAircraftSeats, int flightMileage) {
        this.flightNumber = flightNumber;
        this.aircraft = aircraft;
        this.totalAircraftSeats = totalAircraftSeats;
        this.flightMileage = flightMileage;
    }

//    Add public getter and setter methods for each variable in the Flight class.


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getAircraft() {
        return aircraft;
    }

    public void setAircraft(String aircraft) {
        this.aircraft = aircraft;
    }

    public int getTotalAircraftSeats() {
        return totalAircraftSeats;
    }

    public void setTotalAircraftSeats(int totalAircraftSeats) {
        this.totalAircraftSeats = totalAircraftSeats;
    }

    public int getFlightMileage() {
        return flightMileage;
    }

    public void setFlightMileage(int flightMileage) {
        this.flightMileage = flightMileage;
    }
}
