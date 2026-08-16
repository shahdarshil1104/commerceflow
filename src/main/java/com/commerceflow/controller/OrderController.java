package com.commerceflow.controller;

import com.commerceflow.dto.CreateOrderRequest;
import com.commerceflow.dto.OrderStatusUpdateRequest;
import com.commerceflow.model.CustomerOrder;
import com.commerceflow.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public CustomerOrder create(@Valid @RequestBody CreateOrderRequest request) { return service.create(request); }
    @GetMapping("/{id}") public CustomerOrder one(@PathVariable Long id) { return service.find(id); }
    @GetMapping("/customer/{customerId}") public List<CustomerOrder> byCustomer(@PathVariable Long customerId) { return service.byCustomer(customerId); }
    @PutMapping("/{id}/status") public CustomerOrder status(@PathVariable Long id, @Valid @RequestBody OrderStatusUpdateRequest request) { return service.updateStatus(id, request.status()); }
}
