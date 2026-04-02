package com.ironhack.repository;

import com.ironhack.entity.Customer;
import com.ironhack.entity.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {

    List<Customer> findByName(String name);

    List<Customer> findByStatus(CustomerStatus status);


}
