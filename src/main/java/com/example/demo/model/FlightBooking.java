package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "flightBooking")
public class FlightBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id" ,nullable = false,foreignKey = @ForeignKey(name = "fk_customer"))
    private Customer customer;
    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "flight_id",nullable = false,foreignKey = @ForeignKey(name = "fk_flight"))
    private Flight flight;
    public FlightBooking(){}
    public FlightBooking(Customer customer,Flight flight){
        this.customer=customer;
        this.flight=flight;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}
