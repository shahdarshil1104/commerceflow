package com.commerceflow.service;

import com.commerceflow.exception.BusinessRuleException;
import com.commerceflow.exception.ResourceNotFoundException;
import com.commerceflow.model.Inventory;
import com.commerceflow.model.Product;
import com.commerceflow.repository.InventoryRepository;
import com.commerceflow.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository products; private final InventoryRepository inventory;
    public ProductService(ProductRepository products, InventoryRepository inventory) { this.products = products; this.inventory = inventory; }
    public List<Product> findAll() { return products.findAll(); }
    public Product find(Long id) { return products.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id)); }
    @Transactional
    public Product create(Product product) {
        if (products.existsBySku(product.getSku())) throw new BusinessRuleException("SKU already exists: " + product.getSku());
        Product saved = products.save(product); inventory.save(new Inventory(saved, 0)); return saved;
    }
}
