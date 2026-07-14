/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.boston.smartinventory.repository;

import com.boston.smartinventory.model.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author 5107h
 */
public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {
  
}
