/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.boston.smartinventory.repository;

// Import entities and the JPA repository interface from springframwork.data.jpa.JpaRepository
import com.boston.smartinventory.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author 5107h
 */
//extend the inface to implement the JpaRepository (inheritence)
public interface ProductRepository extends JpaRepository<Product, Long> {
  
}
