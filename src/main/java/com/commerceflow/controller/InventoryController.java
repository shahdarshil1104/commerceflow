package com.commerceflow.controller;

import com.commerceflow.dto.InventoryUpdateRequest;
import com.commerceflow.model.Inventory;
import com.commerceflow.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/inventory")
public class InventoryController {
    private final InventoryService service;
    public InventoryController(InventoryService service) { this.service = service; }
    @GetMapping("/{productId}") public Inventory get(@PathVariable Long productId) { return service.getByProduct(productId); }
    @PutMapping("/{productId}") public Inventory update(@PathVariable Long productId, @Valid @RequestBody InventoryUpdateRequest request) { return service.setQuantity(productId, request.quantity()); }
}
