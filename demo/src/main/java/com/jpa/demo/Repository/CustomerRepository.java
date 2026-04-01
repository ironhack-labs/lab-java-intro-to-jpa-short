package com.jpa.demo.Repository;
import com.jpa.demo.CustomerStatus;
import com.jpa.demo.Entity.Customer;
import com.jpa.demo.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    List<Customer> findByStatus(CustomerStatus status);
}
