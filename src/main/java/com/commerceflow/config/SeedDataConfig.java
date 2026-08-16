package com.commerceflow.config;

import com.commerceflow.model.*;
import com.commerceflow.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;

@Configuration
public class SeedDataConfig {
    @Bean CommandLineRunner seed(ProductRepository products, InventoryRepository inventory, CustomerRepository customers) {
        return args -> {
            if (products.count() == 0) {
                Product p1 = products.save(new Product("LAPTOP-001", "14-inch Developer Laptop", new BigDecimal("1299.99")));
                Product p2 = products.save(new Product("HEADSET-001", "Wireless Headset", new BigDecimal("149.99")));
                Product p3 = products.save(new Product("MOUSE-001", "Ergonomic Mouse", new BigDecimal("59.99")));
                inventory.save(new Inventory(p1, 10)); inventory.save(new Inventory(p2, 25)); inventory.save(new Inventory(p3, 50));
            }
            if (customers.count() == 0) customers.save(new Customer("Demo Customer", "demo@example.com"));
        };
    }
}
