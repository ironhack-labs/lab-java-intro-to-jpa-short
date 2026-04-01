package com.ironhack.firstjpa.entity;

import jakarta.persistence.*;


@Entity
@Table(name="flights")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="flight_id")
    private int flightId;

    @Column(unique = true,nullable = false)
    private String flightNumber;

    private String aircraft;

    private int totalAircraftSeats;

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public int getFlightMileage() {
        return flightMileage;
    }

    public void setFlightMileage(int flightMileage) {
        this.flightMileage = flightMileage;
    }

    public int getTotalAircraftSeats() {
        return totalAircraftSeats;
    }

    public void setTotalAircraftSeats(int totalAircraftSeats) {
        this.totalAircraftSeats = totalAircraftSeats;
    }

    public String getAircraft() {
        return aircraft;
    }

    public void setAircraft(String aircraft) {
        this.aircraft = aircraft;
    }

    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }

    private int flightMileage;

    public Flight(){}

    public Flight(String flightNumber,String aircraft,int totalAircraftSeats,int flightMileage)
    {
        this.flightNumber=flightNumber;
        this.aircraft=aircraft;
        this.totalAircraftSeats=totalAircraftSeats;
        this.flightMileage=flightMileage;
    }
}
