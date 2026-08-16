package com.commerceflow.controller;

import com.commerceflow.model.Customer;
import com.commerceflow.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService service;
    public CustomerController(CustomerService service) { this.service = service; }
    @GetMapping public List<Customer> all() { return service.findAll(); }
    @GetMapping("/{id}") public Customer one(@PathVariable Long id) { return service.find(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Customer create(@Valid @RequestBody Customer c) { return service.create(c); }
}
