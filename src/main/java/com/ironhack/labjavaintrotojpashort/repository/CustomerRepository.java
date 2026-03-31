package com.ironhack.labjavaintrotojpashort.repository;

import com.ironhack.labjavaintrotojpashort.CustomerStatus;
import com.ironhack.labjavaintrotojpashort.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    List<Customer> findByCustomerStatus(CustomerStatus status);

    List<Customer> findByCustomerNameContainingIgnoreCase(String name);
}