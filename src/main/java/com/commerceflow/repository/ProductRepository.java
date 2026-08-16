package com.commerceflow.repository;
import com.commerceflow.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product, Long> { boolean existsBySku(String sku); }
