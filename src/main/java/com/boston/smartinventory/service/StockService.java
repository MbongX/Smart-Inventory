/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.boston.smartinventory.service;

import com.boston.smartinventory.repository.ProductRepository;
import com.boston.smartinventory.repository.StockMovementRepository;
import com.boston.smartinventory.model.StockMovement;
import com.boston.smartinventory.model.MovementType;
import com.boston.smartinventory.model.Category;
import com.boston.smartinventory.model.Product;
import com.boston.smartinventory.config.Constants;
import com.boston.smartinventory.service.ProductService;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 *
 * @author 5107h
 */
// Annote the service Class with the @Service Annotation
@Service
public class StockService {

  private final ProductRepository _productRepository;
  private final StockMovementRepository _stockMovementRepository;
  private final ProductService _productService;

  // Dependency Injection of repository and service classes into constructor
  public StockService(ProductRepository productRepository, StockMovementRepository stockMovementRepository, ProductService productService) {
    this._productRepository = productRepository;
    this._stockMovementRepository = stockMovementRepository;
    this._productService = productService;
  }

  // Private methods | custom methods
  private void recordMovement(Product product, MovementType type, int quantity) {
    StockMovement movement = new StockMovement();
    movement.setProduct(product);
    movement.setType(type);
    movement.setQuantity(quantity);
    movement.setMovementDate(LocalDate.now());

    //save to database
    _stockMovementRepository.save(movement);
  }

  public Product inbound(Long productId, int quantity) {
    Product product = _productService.getProductById(productId);
    // Increasing the current quantity
    product.setCurrentQuantity(product.getCurrentQuantity() + quantity);
    recordMovement(product, MovementType.INBOUND, quantity);

    return _productRepository.save(product);
  }

  public Product outbound(Long productId, int quantity) {
    Product product = _productService.getProductById(productId);
    // Validating if stock is sufficient
    if (product.getCurrentQuantity() - quantity < 0) {
      throw new IllegalStateException("Insufficient stock for product : " + product.getName());
    }
    // Else if stock is enough we continue 
    product.setCurrentQuantity(product.getCurrentQuantity() - quantity);

    // Record Stock Movement | Type Outbound
    recordMovement(product, MovementType.OUTBOUND, quantity);
    // Save transaction to database 
    return _productRepository.save(product);
  }

  // Calculating total inventory value
  public BigDecimal totalInventoryValue() {
    return _productRepository.findAll().stream()
            .map(
                    p -> p.getCostPrice().multiply(BigDecimal.valueOf(p.getCurrentQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add)
            .setScale(Constants.MONEY_SCALE, RoundingMode.HALF_UP);
  }

  public Map<Category, BigDecimal> valueByCategory() {
    return _productRepository.findAll().stream()
            .collect(Collectors.groupingBy(
                    Product::getCategory,
                    Collectors.mapping(
                            p -> p.getCostPrice().multiply(BigDecimal.valueOf(p.getCurrentQuantity())),
                            Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)
                    )
            ));
  }

  // Get all products that are set to expire soon within the inventory
  public List<Product> expiringSoon() {
    LocalDate cutoff = LocalDate.now().plusDays(Constants.EXPIRY_WARNING_DAYS);
    return _productRepository.findAll().stream()
            .filter(p -> !p.getExpiryDate().isAfter(cutoff))
            .collect(Collectors.toList());
  }

  // Get capacity usage on product
  public BigDecimal capacityUsedPercentage(Product product) {
    if (product.getMaxCapacity() == 0) {
      return BigDecimal.ZERO;
    }
    return BigDecimal.valueOf(product.getCurrentQuantity())
            .multiply(BigDecimal.valueOf(100))
            .divide(BigDecimal.valueOf(product.getMaxCapacity()), 2, RoundingMode.HALF_UP);
  }
}
