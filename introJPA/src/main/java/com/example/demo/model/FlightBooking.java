package com.example.demo.model;

import jakarta.persistence.*;

/**
 * FlightBooking entity - Simple version as requested by the lab.
 * Only stores customerId and flightId as Integer fields (no @ManyToOne relationships).
 */
@Entity
@Table(name = "flight_bookings")
public class FlightBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private Integer bookingId;

    @Column(name = "customer_id", nullable = false)
    private Integer customerId;

    @Column(name = "flight_id", nullable = false)
    private Integer flightId;

    // Empty constructor for Hibernate
    public FlightBooking() {}

    // Parameterized constructor
    public FlightBooking(Integer customerId, Integer flightId) {
        this.customerId = customerId;
        this.flightId = flightId;
    }

    // Getters and Setters
    public Integer getBookingId() { return bookingId; }
    public void setBookingId(Integer bookingId) { this.bookingId = bookingId; }

    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

    public Integer getFlightId() { return flightId; }
    public void setFlightId(Integer flightId) { this.flightId = flightId; }
}