package com.example.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ecommerce.models.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    
}
