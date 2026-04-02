package com.ironhack.labjavaintrotojpashort.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private CustomerStatus status= CustomerStatus.None;

    @Column(name = "total_mileage")
    private  int totalMileage;

    public Customer() {
    }

    public Customer( String name, CustomerStatus status, int totalMileage) {
        this.name = name;
        this.status = status;
        this.totalMileage = totalMileage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CustomerStatus getStatus() {
        return status;
    }

    public void setStatus(CustomerStatus status) {
        this.status = status;
    }

    public int getTotalMileage() {
        return totalMileage;
    }

    public void setTotalCustomerMileage(int totalMileage) {
        this.totalMileage = totalMileage;
    }
}
