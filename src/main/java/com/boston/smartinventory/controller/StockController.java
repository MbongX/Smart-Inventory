/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.boston.smartinventory.controller;

import com.boston.smartinventory.dto.StockRequest;
import com.boston.smartinventory.model.Product;
import com.boston.smartinventory.service.StockService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 *
 * @author 5107h
 */
@RestController
@RequestMapping("/api/stock")
public class StockController {

  private final StockService _stockService;

  public StockController(StockService stockService) {
    this._stockService = stockService;
  }

  @PostMapping("/inbound")
  public Product inbound(@Valid @RequestBody StockRequest request) {
    return _stockService.inbound(request.getProductId(), request.getQuantity());
  }

  @PostMapping("/outbound")
  public Product outbound(@Valid @RequestBody StockRequest request) {
    return _stockService.outbound(request.getProductId(), request.getQuantity());
  }
}
