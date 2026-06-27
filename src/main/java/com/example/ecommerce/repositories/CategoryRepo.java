package com.example.ecommerce.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ecommerce.models.Category;

@Repository
public interface CategoryRepo extends JpaRepository<Category,Long> {
    
}
