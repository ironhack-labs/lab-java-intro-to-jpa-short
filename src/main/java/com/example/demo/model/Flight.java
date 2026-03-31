package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Flight")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Id;
    @Column(name = "flightNumber", nullable = false,length = 100,unique = true)
    private String flightNumber;
    @Column(nullable = false,length = 100)
    private String aircraft;
    @Column(nullable = false,length = 100)
    private Integer totalIntegerSeats;
    @Column(nullable = false,length = 100)
    private Integer flightMileage;
    public Flight(){}

    public Integer getFlightId() {
        return Id;
    }

    public void setFlightId(Integer Id) {
        this.Id = Id;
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

    public Integer getTotalIntegerSeats() {
        return totalIntegerSeats;
    }

    public void setTotalIntegerSeats(Integer totalIntegerSeats) {
        this.totalIntegerSeats = totalIntegerSeats;
    }

    public Integer getFlightMileage() {
        return flightMileage;
    }

    public void setFlightMileage(Integer flightMileage) {
        this.flightMileage = flightMileage;
    }

    public Flight(String flightNumber, String aircraft, Integer totalIntegerSeats, Integer flightMileage){
        this.flightNumber=flightNumber;
        this.aircraft=aircraft;
        this.totalIntegerSeats=totalIntegerSeats;
        this.flightMileage=flightMileage;
    }
}
