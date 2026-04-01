package com.ironhack.firstjpa.entity;

import jakarta.persistence.*;

@Entity
@Table(name="flight_bookings")
public class FlightBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingId;

    @Column(name = "customer_id", nullable = false)
    private int customerId;

    @Column(name = "flight_id", nullable = false)
    private int flightId;

    public FlightBooking(){}

    public FlightBooking(int flightId, int customerId) {
        this.flightId = flightId;
        this.customerId = customerId;
    }

    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

}
