/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.boston.smartinventory.service;

import com.boston.smartinventory.model.Product;
import com.boston.smartinventory.repository.ProductRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author 5107h
 */
//A service is usally denoted with a '@Service' annotation
@Service
public class ProductService {

  // Performing Dependancy Injection -> through injecting the repository into the service's constructor thus making it available for use without having to instantiate the repository
  private final ProductRepository _productRepository;

  public ProductService(ProductRepository productRepository) {
    this._productRepository = productRepository;
  }

  // A service method to handle product creation
  public Product createNewProduct(Product product) {
    // Can add additional validation here -> This can be to catch any error or security vulnerability before being triggered by the modal/database
    return _productRepository.save(product);
  }

  public List<Product> getAllProducts() {
    return _productRepository.findAll();
  }

// Get a specific Product by its id
  public Product getProductById(Long productId) {
    return _productRepository.findById(productId).orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId)); // this enables the service to return an exception if the product with the provided id does not exist
  }

  public Product updateExistingProductById(Long productId, Product update){
    Product existing = getProductById(productId);
    
    
    if (existing.getName() == null && "".equals(existing.getName())){
      // if product does not exist continue throw an exception
      throw new IllegalArgumentException("Update failed: Product not found ("+productId+")");
    }
    
    //else continue and update the product
    existing.setName(update.getName());
    existing.setCategory(update.getCategory());
    existing.setCostPrice(update.getCostPrice());
    existing.setRetailPrice(update.getRetailPrice());
    existing.setExpiryDate(update.getExpiryDate());
    existing.setMaxCapacity(update.getMaxCapacity());
    existing.setCurrentQuantity(update.getCurrentQuantity());
    
    return _productRepository.save(existing);
  }
}
