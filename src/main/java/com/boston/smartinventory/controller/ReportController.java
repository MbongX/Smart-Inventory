/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package com.boston.smartinventory.controller;

import com.boston.smartinventory.model.Category;
import com.boston.smartinventory.model.Product;
import com.boston.smartinventory.service.StockService;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 *
 * @author 5107h
 */
@RestController
@RequestMapping("/api/reports")
public class ReportController {

  private final StockService _stockService;

  public ReportController(StockService stockService) {
    this._stockService = stockService;
  }

  @GetMapping("/value")
  public Map<String, Object> totalValue() {
    BigDecimal total = _stockService.totalInventoryValue();
    Map<Category, BigDecimal> byCategory = _stockService.valueByCategory();
    return Map.of("totalValue", total.toPlainString(), "byCategory", byCategory);
  }

  @GetMapping("/expiring-soon")
  public List<Product> expiringSoon() {
    return _stockService.expiringSoon();
  }
}
