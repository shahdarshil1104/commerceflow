package com.commerceflow.service;

import com.commerceflow.exception.ResourceNotFoundException;
import com.commerceflow.model.Inventory;
import com.commerceflow.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {
    private final InventoryRepository repository;
    public InventoryService(InventoryRepository repository) { this.repository = repository; }
    public Inventory getByProduct(Long productId) { return repository.findByProductId(productId).orElseThrow(() -> new ResourceNotFoundException("Inventory not found for product: " + productId)); }
    @Transactional public Inventory setQuantity(Long productId, int quantity) { Inventory i = getByProduct(productId); i.setQuantity(quantity); return repository.save(i); }
}
