package com.commerceflow.service;

import com.commerceflow.dto.CreateOrderRequest;
import com.commerceflow.exception.BusinessRuleException;
import com.commerceflow.model.*;
import com.commerceflow.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class OrderServiceTest {
    private OrderRepository orders; private CustomerRepository customers; private ProductRepository products; private InventoryRepository inventory; private OrderService service;
    @BeforeEach void setup() { orders = mock(OrderRepository.class); customers = mock(CustomerRepository.class); products = mock(ProductRepository.class); inventory = mock(InventoryRepository.class); service = new OrderService(orders, customers, products, inventory); }
    @Test void createsOrderAndDecrementsInventory() {
        Customer c = new Customer("A", "a@a.com"); Product p = new Product("SKU", "Mouse", new BigDecimal("20.00")); Inventory i = new Inventory(p, 5);
        when(customers.findById(1L)).thenReturn(Optional.of(c)); when(products.findById(2L)).thenReturn(Optional.of(p)); when(inventory.findByProductId(any())).thenReturn(Optional.of(i)); when(orders.save(any())).thenAnswer(x -> x.getArgument(0));
        CustomerOrder result = service.create(new CreateOrderRequest(1L, List.of(new CreateOrderRequest.Item(2L, 2))));
        assertEquals(new BigDecimal("40.00"), result.getTotal()); assertEquals(3, i.getQuantity()); verify(inventory).save(i);
    }
    @Test void rejectsOrderWhenStockIsInsufficient() {
        Customer c = new Customer("A", "a@a.com"); Product p = new Product("SKU", "Mouse", new BigDecimal("20.00")); Inventory i = new Inventory(p, 1);
        when(customers.findById(1L)).thenReturn(Optional.of(c)); when(products.findById(2L)).thenReturn(Optional.of(p)); when(inventory.findByProductId(any())).thenReturn(Optional.of(i));
        assertThrows(BusinessRuleException.class, () -> service.create(new CreateOrderRequest(1L, List.of(new CreateOrderRequest.Item(2L, 2)))));
        verify(orders, never()).save(any());
    }
}
