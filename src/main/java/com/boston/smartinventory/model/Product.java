/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.boston.smartinventory.model;

//Entity Imports in SpringBoot including validations for db schema 
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;


/**
 *
 * @author 5107h
 */

// We need to annote this class as an entity so that SpringBoot is aware that it should treat this class as a db entity(db table definition)
@Entity
public class Product {
  //PK Auto GeneratedValue on Identity (PK)
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
 
  @NotBlank(message = "Product name is required")
  private String name;
  
  @Enumerated(EnumType.STRING)
  @NotNull(message = "Category is required")
  private Category category;
  
  @NotNull(message = "Cost price is required")
  @DecimalMin(value = "0.0", message = "Cost price must be positive")
  private BigDecimal costPrice;
  
  @NotNull(message = "Retail price is required")
  @DecimalMin(value = "0.0", message = "Retail price must be positive")
  private BigDecimal retailPrice;
  
  @NotNull(message = "Expiry Date is required")
  private LocalDate expiryDate;
  
  @Min(value = 1, message = "Max quantity must be greater than 0")
  private int maxCapacity;
  
  @Min(value = 0, message = "Current quantity cannot be negative")
  private int currentQuantity;
  
  //Getters and setters
  public Long getId(){
    return id;
  }
  //Name
  public String getName(){
    return name;
  }
  public void setName(String newName){
    this.name = newName;
  }
  //Category
  public Category getCategory(){
    return category;
  }
  public void setCategory(Category newCategory){
    this.category = newCategory;
  }
  //CostPrice
  public BigDecimal getCostPrice(){
    return costPrice;
  }
  public void setCostPrice(BigDecimal newCostPrice){
    this.costPrice = newCostPrice;
  }
  //RetailPrice
  public BigDecimal getRetailPrice(){
    return retailPrice;
  }
  public void setRetailPrice(BigDecimal newRetailPrice){
    this.retailPrice = newRetailPrice;
  }
  //ExpiryDate
  public LocalDate getExpiryDate(){
    return expiryDate;
  }
  public void setExpiryDate(LocalDate newExpiryDate){
    this.expiryDate = newExpiryDate;
  }
  //MaxCapacity
  public int getMaxCapacity(){
    return maxCapacity;
  }  
  public void setMaxCapacity(int newMaxCapacity){
    this.maxCapacity = newMaxCapacity;
  }
  //CurrentQuantity
  public int getCurrentQuantity(){
    return currentQuantity;
  }
  public void setCurrentQuantity(int newCurrentQuantity){
    this.currentQuantity = newCurrentQuantity;
  }
}