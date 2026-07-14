/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.boston.smartinventory.dto;

import jakarta.validation.constraints.*;

/**
 *
 * @author 5107h
 */
public class StockRequest {
  @NotNull
  private Long productId;
  @Min(1)
  private int quantity;
  
  public Long getProductId(){
    return productId;
  }
  public void setProductId(long newProductId){
   this.productId = newProductId;
  }
  
  public int getQuantity(){
    return quantity;
  }
  public void setQuantity(int newQuantity){
    this.quantity = newQuantity;
  }
}
