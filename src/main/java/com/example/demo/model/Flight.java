package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "flights")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,length = 100)
    private String flightNumber;
    @Column(nullable = false,length = 100)
    private String aircraft;
    @Column(nullable = false,length = 20)
    private Integer totalAircraftSeats;
    @Column(nullable = false,length = 20)
    private Integer flightMileage;
    public Flight(){}
    public Flight(String flightNumber,String aircraft,Integer totalAircraftSeats,Integer flightMileage){
        this.flightNumber=flightNumber;
        this.aircraft=aircraft;
        this.totalAircraftSeats=totalAircraftSeats;
        this.flightMileage=flightMileage;
    }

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

    public Integer getTotalAircraftSeats() {
        return totalAircraftSeats;
    }

    public void setTotalAircraftSeats(Integer totalAircraftSeats) {
        this.totalAircraftSeats = totalAircraftSeats;
    }

    public Integer getFlightMileage() {
        return flightMileage;
    }

    public void setFlightMileage(Integer flightMileage) {
        this.flightMileage = flightMileage;
    }
}
