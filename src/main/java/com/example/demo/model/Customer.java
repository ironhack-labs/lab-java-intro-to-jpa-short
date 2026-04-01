package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,length = 100)
    private String name;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;
    @Column(nullable = false,length = 20)
    private Integer totalCustomerMileAge;
    public Customer(){}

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

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Integer getTotalCustomerMileAge() {
        return totalCustomerMileAge;
    }

    public void setTotalCustomerMileAge(Integer totalCustomerMileAge) {
        this.totalCustomerMileAge = totalCustomerMileAge;
    }

    public Customer(String name, Status status, Integer totalCustomerMileAge){
        this.name=name;
        this.status=status;
        this.totalCustomerMileAge=totalCustomerMileAge;
    }
}
