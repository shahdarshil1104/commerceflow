package com.commerceflow.service;

import com.commerceflow.exception.BusinessRuleException;
import com.commerceflow.exception.ResourceNotFoundException;
import com.commerceflow.model.Customer;
import com.commerceflow.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;
    public CustomerService(CustomerRepository repository) { this.repository = repository; }
    public List<Customer> findAll() { return repository.findAll(); }
    public Customer find(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id)); }
    public Customer create(Customer c) { if (repository.existsByEmail(c.getEmail())) throw new BusinessRuleException("Email already exists: " + c.getEmail()); return repository.save(c); }
}
