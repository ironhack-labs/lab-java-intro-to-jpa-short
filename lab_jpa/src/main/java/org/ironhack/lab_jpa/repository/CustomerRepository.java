package org.ironhack.lab_jpa.repository;

import org.ironhack.lab_jpa.entity.Customer;
import org.ironhack.lab_jpa.enum1.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {
    Optional<Customer> findByCustomerStatus(CustomerStatus customerStatus);



}
