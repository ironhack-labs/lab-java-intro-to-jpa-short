package com.example.lab_3_unit3.entity;

import jakarta.persistence.*;

@Entity
@Table (name = "customers")
public class Customer {
//    customerId (integer): an auto-generated unique identifier, private member
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    customerName (string): private member
    @Column (nullable = false,length = 50)
    private String name;

//    customerStatus (string): representing an enum, private member
    @Enumerated(EnumType.STRING)
    private CustomerStatus customerStatus;

//    totalCustomerMileage (integer): private member
    @Column
    private int totalCustomerMileage;

//    Add an empty constructor to the Customer class for Hibernate to create new instances of the class.
    public Customer(){
    }
//    Add a parameterized constructor to the Customer class that takes customerName, customerStatus and totalCustomerMileage as parameters.

    public Customer(String name, CustomerStatus customerStatus, int totalCustomerMileage) {
        this.name = name;
        this.customerStatus = customerStatus;
        this.totalCustomerMileage = totalCustomerMileage;
    }

//    Add public getter and setter methods for each variable in the Customer class.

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

    public CustomerStatus getCustomerStatus() {
        return customerStatus;
    }

    public void setCustomerStatus(CustomerStatus customerStatus) {
        this.customerStatus = customerStatus;
    }

    public int getTotalCustomerMileage() {
        return totalCustomerMileage;
    }

    public void setTotalCustomerMileage(int totalCustomerMileage) {
        this.totalCustomerMileage = totalCustomerMileage;
    }
}

