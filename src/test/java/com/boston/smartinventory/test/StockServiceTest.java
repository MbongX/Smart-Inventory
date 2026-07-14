/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.boston.smartinventory.test;

import com.boston.smartinventory.model.*;
import com.boston.smartinventory.repository.*;
import com.boston.smartinventory.service.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author 5107h
 */
class StockServiceTest {

    @Mock private ProductRepository productRepository;
    @Mock private StockMovementRepository movementRepository;
    private StockService stockService;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        stockService = new StockService(productRepository, movementRepository, productService);
    }

    @Test
    void totalInventoryValue_calculatesExactBigDecimal() {
        Product p1 = buildProduct(new BigDecimal("10.50"), 4);
        Product p2 = buildProduct(new BigDecimal("3.33"), 3);
        when(productRepository.findAll()).thenReturn(List.of(p1, p2));

        BigDecimal result = stockService.totalInventoryValue();

        assertEquals(new BigDecimal("51.99"), result);
    }

    @Test
    void outbound_rejectsWhenInsufficientStock() {
        Product product = buildProduct(new BigDecimal("5.00"), 2);
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

      IllegalStateException assertThrows = assertThrows(IllegalStateException.class, () -> stockService.outbound(1L, 5));
    }

    private Product buildProduct(BigDecimal costPrice, int quantity) {
        Product product = new Product();
        product.setCostPrice(costPrice);
        product.setCurrentQuantity(quantity);
        product.setExpiryDate(LocalDate.now().plusDays(60));
        product.setCategory(Category.DAIRY);
        return product;
    }
}