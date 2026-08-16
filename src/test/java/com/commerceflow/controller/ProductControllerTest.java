package com.commerceflow.controller;

import com.commerceflow.model.Product;
import com.commerceflow.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;
import java.util.List;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {
    @Autowired MockMvc mvc;
    @MockBean ProductService service;
    @Test void returnsProducts() throws Exception {
        when(service.findAll()).thenReturn(List.of(new Product("SKU-1", "Keyboard", new BigDecimal("99.99"))));
        mvc.perform(get("/api/products")).andExpect(status().isOk()).andExpect(jsonPath("$[0].sku").value("SKU-1"));
    }
}
