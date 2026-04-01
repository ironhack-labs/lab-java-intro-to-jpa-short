package com.example.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="flights")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer flightId;

    @Column(unique = true,nullable = false)
    private String flightNumber;

    @Column(nullable = false)
    private String aircraft;

    @Column(nullable = false)
    private Integer totalAircraftSeats;

    @Column(nullable = false)
    private Integer flightMileage;

    public Flight(){}

    public  Flight(String flightNumber,String aircraft,Integer totalAircraftSeats, Integer flightMileage){
        this.flightNumber=flightNumber;
        this.aircraft=aircraft;
        this.totalAircraftSeats=totalAircraftSeats;
        this.flightMileage=flightMileage;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber= flightNumber;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public Integer getFlightId() {
        return flightId;
    }

    public void setFlightId(Integer flightId) {
        this.flightId = flightId;
    }

    public String getAircraft() {
        return aircraft;
    }

    public void setAircraft(String aircraft) {
        this.aircraft = aircraft;
    }

    public void setTotalAircraftSeats(Integer totalAircraftSeats) {
        this.totalAircraftSeats = totalAircraftSeats;
    }

    public Integer getTotalAircraftSeats() {
        return totalAircraftSeats;
    }

    public Integer getFlightMileage() {
        return flightMileage;
    }

    public void setFlightMileage(Integer flightMileage) {
        this.flightMileage = flightMileage;
    }
}
