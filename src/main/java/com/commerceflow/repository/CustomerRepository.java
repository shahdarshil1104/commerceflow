package com.commerceflow.repository;
import com.commerceflow.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CustomerRepository extends JpaRepository<Customer, Long> { boolean existsByEmail(String email); }
