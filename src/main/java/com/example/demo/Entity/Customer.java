package com.example.demo.Entity;

import jakarta.persistence.*;


@Entity
@Table(name = "customers")
public class Customer{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customerId;

    @Column(nullable = false, length = 20)
    private  String customerName;


    @Enumerated(EnumType.STRING)
    @Column(length=20)
    private CustomerStatus customerStatus;

    @Column(nullable = false)
    private Integer totalCustomerMileage;
    public Customer(){}

    public Customer(String  customerName,CustomerStatus customerStatus ,Integer totalCustomerMileage  ){
        this.customerName=customerName;
        this.customerStatus=customerStatus;
        this.totalCustomerMileage=totalCustomerMileage;

    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getTotalCustomerMileage() {
        return totalCustomerMileage;
    }

    public void setTotalCustomerMileage(int totalCustomerMileage) {
        this.totalCustomerMileage = totalCustomerMileage;
    }

    public CustomerStatus getCustomerStatus() {
        return customerStatus;
    }

    public void setCustomerStatus(CustomerStatus customerStatus) {
        this.customerStatus = customerStatus;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}
