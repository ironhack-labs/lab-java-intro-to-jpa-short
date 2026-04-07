package com.example.demo.model;

import jakarta.persistence.*;

/**
 * FlightBooking is the join entity representing a booking made by a customer for a specific flight.
 * This creates a many-to-many relationship between Customer and Flight with an explicit join table.
 * Foreign key constraints are defined via @JoinColumn.
 */
@Entity
@Table(name = "flight_bookings")
public class FlightBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private Integer bookingId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_flightbooking_customer"))
    private Customer customer;   // Reference to Customer entity

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flight_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_flightbooking_flight"))
    private Flight flight;       // Reference to Flight entity

    // Empty constructor required by Hibernate
    public FlightBooking() {
    }

    // Parameterized constructor as requested (using IDs for simplicity in some cases)
    public FlightBooking(Integer customerId, Integer flightId) {
        // Note: In real usage we set full entities, but constructor accepts IDs if needed
        // For JPA it's better to set entities, but we follow the exact requirement
        this.customer = new Customer();
        this.customer.setCustomerId(customerId);

        this.flight = new Flight();
        this.flight.setFlightId(flightId);
    }

    // Getters and Setters
    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    // Helper methods to get IDs directly (useful for some queries)
    public Integer getCustomerId() {
        return customer != null ? customer.getCustomerId() : null;
    }

    public Integer getFlightId() {
        return flight != null ? flight.getFlightId() : null;
    }
}