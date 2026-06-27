package com.example.ecommerce.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecommerce.dtos.CategoryRequestDTO;
import com.example.ecommerce.dtos.CategoryResponseDTO;
import com.example.ecommerce.models.Category;
import com.example.ecommerce.repositories.CategoryRepo;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    public CategoryResponseDTO createCategory(CategoryRequestDTO requestDTO) {

        Category category = mapToEntity(requestDTO);
        category.setCreatedAt(LocalDateTime.now());
        

        Category savedCategory = categoryRepo.save(category);

        return mapToDTO(savedCategory);
    }

    public CategoryResponseDTO getCategoryById(Long categoryId) {

        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));

        return mapToDTO(category);
    }

    public List<CategoryResponseDTO> getAllCategories() {

        return categoryRepo.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public String deletedCategory(Long categoryId) {

        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));

        category.setIsDeleted(true);
        category.setIsActive(false);

        categoryRepo.save(category);

        return "Category with id: " + categoryId + " has been deleted successfully.";
    }

    public CategoryResponseDTO updateCategory(Long categoryId,
            CategoryRequestDTO requestDTO) {

        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));

        category = mapToEntity(requestDTO, category);

        Category updatedCategory = categoryRepo.save(category);

        return mapToDTO(updatedCategory);
    }

    // =========================
    // Mapping Methods
    // =========================

    private Category mapToEntity(CategoryRequestDTO requestDTO) {
        return mapToEntity(requestDTO, new Category());
    }

    private Category mapToEntity(CategoryRequestDTO requestDTO,
            Category category) {

        category.setName(requestDTO.getName());
        category.setDescription(requestDTO.getDescription());
        category.setImageUrl(requestDTO.getImageUrl());
        category.setUpdatedAt(LocalDateTime.now());

        return category;
    }

    private CategoryResponseDTO mapToDTO(Category category) {

        CategoryResponseDTO dto = new CategoryResponseDTO();

        dto.setCategoryId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        dto.setImageUrl(category.getImageUrl());

        // if your DTO contains these fields
        dto.setCreatedAt(category.getCreatedAt());
        dto.setUpdatedAt(category.getUpdatedAt());

        return dto;
    }
}