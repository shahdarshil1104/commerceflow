package com.commerceflow.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Column(nullable = false, unique = true)
    private String sku;
    @NotBlank @Column(nullable = false)
    private String name;
    @NotNull @DecimalMin("0.0") @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    public Product() {}
    public Product(String sku, String name, BigDecimal price) { this.sku = sku; this.name = name; this.price = price; }
    public Long getId() { return id; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
