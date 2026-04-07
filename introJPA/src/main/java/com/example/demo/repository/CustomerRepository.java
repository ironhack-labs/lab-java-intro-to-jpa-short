package com.example.demo.repository;

import com.example.demo.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Customer entity providing CRUD operations.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    // We can add custom queries here if needed later
}