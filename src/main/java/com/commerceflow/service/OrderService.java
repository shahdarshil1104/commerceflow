package com.commerceflow.service;

import com.commerceflow.dto.CreateOrderRequest;
import com.commerceflow.exception.BusinessRuleException;
import com.commerceflow.exception.ResourceNotFoundException;
import com.commerceflow.model.*;
import com.commerceflow.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class OrderService {
    private final OrderRepository orders; private final CustomerRepository customers; private final ProductRepository products; private final InventoryRepository inventory;
    public OrderService(OrderRepository orders, CustomerRepository customers, ProductRepository products, InventoryRepository inventory) {
        this.orders = orders; this.customers = customers; this.products = products; this.inventory = inventory;
    }
    @Transactional
    public CustomerOrder create(CreateOrderRequest request) {
        Customer customer = customers.findById(request.customerId()).orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + request.customerId()));
        CustomerOrder order = new CustomerOrder(); order.setCustomer(customer);
        BigDecimal total = BigDecimal.ZERO;
        Map<Long, Integer> consolidatedItems = new LinkedHashMap<>();
        for (CreateOrderRequest.Item item : request.items()) {
            consolidatedItems.merge(item.productId(), item.quantity(), Integer::sum);
        }
        for (Map.Entry<Long, Integer> entry : consolidatedItems.entrySet()) {
            CreateOrderRequest.Item req = new CreateOrderRequest.Item(entry.getKey(), entry.getValue());
            Product product = products.findById(req.productId()).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + req.productId()));
            Inventory stock = inventory.findByProductId(product.getId()).orElseThrow(() -> new ResourceNotFoundException("Inventory missing for product: " + product.getId()));
            if (stock.getQuantity() < req.quantity()) throw new BusinessRuleException("Insufficient inventory for " + product.getSku() + ". Available: " + stock.getQuantity());
            stock.setQuantity(stock.getQuantity() - req.quantity());
            inventory.save(stock);
            OrderItem item = new OrderItem(order, product, req.quantity(), product.getPrice());
            order.getItems().add(item);
            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(req.quantity())));
        }
        order.setTotal(total); return orders.save(order);
    }
    public CustomerOrder find(Long id) { return orders.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id)); }
    public List<CustomerOrder> byCustomer(Long customerId) { return orders.findByCustomerIdOrderByCreatedAtDesc(customerId); }
    @Transactional public CustomerOrder updateStatus(Long id, OrderStatus status) { CustomerOrder order = find(id); order.setStatus(status); return orders.save(order); }
}
