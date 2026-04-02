package com.ironhack.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "flights")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    private String number;

    @Column(length = 100)
    private String aircraft;

    @Column(name = "total_aircraft_seats")
    private int totalAircraftSeats;

    @Column(length = 100)
    private int mileage;


    public Flight() {
    }

    public Flight(String number, String aircraft, int totalAircraftSeats, int mileage) {
        this.number = number;
        this.aircraft = aircraft;
        this.totalAircraftSeats = totalAircraftSeats;
        this.mileage = mileage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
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

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }
}
