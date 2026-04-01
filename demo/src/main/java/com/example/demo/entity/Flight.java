package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name="flights")
public class Flight {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="flight_id")
    private Integer flightId;

    @Column(nullable=false,name="flight_number",unique=true)
    private String flightNumber;

    private String aircraft;

    @Column(name="total_aircraft_seats")
    private Integer totalAircraftSeats;

    @Column(name="flight_mileage")
    private Integer flightMileage;

    public Flight() {}

    public Flight(String flightNumber,String  aircraft,Integer totalAircraftSeats,Integer flightMileage){
        this.flightNumber=flightNumber;
        this.aircraft=aircraft;
        this.totalAircraftSeats=totalAircraftSeats;
        this.flightMileage=flightMileage;
    }

}
