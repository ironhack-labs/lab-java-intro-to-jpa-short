package com.example.demo.repository;

import com.example.demo.entity.Customer;
import com.example.demo.entity.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    public List<Customer> findByName(String name);
    public List<Customer> findByStatus(CustomerStatus status);
    public List<Customer> findByTotalCustomerMileageGreaterThan(Integer mileage);
}
