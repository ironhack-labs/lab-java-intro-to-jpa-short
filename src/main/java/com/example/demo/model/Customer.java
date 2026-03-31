package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Id;
    @Column(name = "name", nullable = false,length = 100)
    private String name;
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private CustomerStatus customerStatus;
    @Column(name = "totalCustomerMileage",length = 100,nullable = false)
    private Integer totalCustomerMileage;
    public Customer(){}
    public Customer(String name, CustomerStatus customerStatus, Integer totalCustomerMileage){
        this.name=name;
        this.customerStatus=customerStatus;
        this.totalCustomerMileage=totalCustomerMileage;
    }

    public Integer getId() {
        return Id;
    }

    public void setId(Integer Id) {
        this.Id = Id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CustomerStatus getCustomerStatus() {
        return customerStatus;
    }

    public void setCustomerStatus(CustomerStatus customerStatus) {
        this.customerStatus = customerStatus;
    }

    public Integer getTotalCustomerMileage() {
        return totalCustomerMileage;
    }

    public void setTotalCustomerMileage(Integer totalCustomerMileage) {
        this.totalCustomerMileage = totalCustomerMileage;
    }
}
