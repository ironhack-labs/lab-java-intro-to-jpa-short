package com.ironhack.labjavaintrotojpashort.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "flights")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String number;

    @Column(nullable = false, length = 100)
    private String aircraft;

    @Column(nullable = false, length = 100)
    private String totalAircraftSeats;

    @Column(nullable = false, length = 100)
    private int mileage;

    public Flight() {
    }

    public Flight(String number, String aircraft, String totalSeats, int mileage) {
        this.number = number;
        this.aircraft = aircraft;
        this.totalAircraftSeats = totalSeats;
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

    public String getTotalAircraftSeats() {
        return totalAircraftSeats;
    }

    public void setTotalAircraftSeats(String totalAircraftSeats) {
        this.totalAircraftSeats = totalAircraftSeats;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }
}
