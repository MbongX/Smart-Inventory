/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.boston.smartinventory.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;

/**
 *
 * @author 5107h
 */
// We need to annote this class as an entity so that SpringBoot is aware that it should treat this class as a db entity(db table definition)
@Entity
public class StockMovement {
    //PK Auto GeneratedValue on Identity (PK)
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  
  @Enumerated(EnumType.STRING)
  private MovementType type;
  
  private int quantity;
  private LocalDate movementDate;
  
  //Reference/Declaring the relationship between Product - SockMovement
  @ManyToOne
  @JoinColumn(name = "product_id")
  private Product product;
  
  //Getters and setters
  public Long getId(){
    return id;
  }
  
  public MovementType getType(){
    return type;
  }
  public void setType(MovementType newType){
    this.type = newType;
  }
  
  public LocalDate getMovementDate(){
    return movementDate;
  }
  public void setMovementDate(LocalDate newMovementDate){
    this.movementDate = newMovementDate;
  }
  
  public int getQuantity(){
    return quantity;
  }
  public void setQuantity(int newQuantity){
    this.quantity = newQuantity;
  }
  
  public Product getProduct(){
    return product;
  }
  public void setProduct(Product newProduct){
    this.product = newProduct;
  }
  
}
