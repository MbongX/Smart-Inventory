/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.boston.smartinventory.controller;

import com.boston.smartinventory.model.Product;
import com.boston.smartinventory.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 *
 * @author 5107h
 */
// For REST controllers, we annote these with the following annotations
@RestController
// Annoting the base endpoint for this controller
@RequestMapping("/api/products")
public class ProductController {

  private final ProductService _productService;

  public ProductController(ProductService productService) {
    this._productService = productService;
  }

  // Post Endpoint to create a product within the backend/database
  @PostMapping
  public Product create(@Valid @RequestBody Product product) {
    return _productService.createNewProduct(product);
  }

  // Get endpoint to fetch a list of all the products
  @GetMapping
  public List<Product> getAllProducts() {
    return _productService.getAllProducts();
  }

  // Query a product via it's product ID
  @GetMapping("/{productId}")
  public Product getProductById(@PathVariable Long productId) {
    return _productService.getProductById(productId);
  }

  // Update Endpoint to update an existing prouct in the inventory
  @PutMapping("/productId")
  public Product update(@PathVariable Long productId, @Valid @RequestBody Product product) {
    return _productService.updateExistingProductById(productId, product);
  }
}
