package com.example.ecommerce.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecommerce.dtos.ProductRequestDTO;
import com.example.ecommerce.dtos.ProductResponseDTO;
import com.example.ecommerce.models.Product;
import com.example.ecommerce.models.Category;
import com.example.ecommerce.repositories.CategoryRepo;
import com.example.ecommerce.repositories.ProductRepo;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CategoryRepo categoryRepo;

    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {

        Product product = mapToEntity(requestDTO);
        product.setCreatedAt(LocalDateTime.now());
       
        Product savedProduct = productRepo.save(product);

        return mapToDTO(savedProduct);
    }

    public ProductResponseDTO getProductById(Long productId) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));
        System.out.println("Product found: " + product.getCreatedAt() + " " + product.getUpdatedAt());
        return mapToDTO(product);
    }

    public List<ProductResponseDTO> getAllProducts() {

        return productRepo.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public String deleteProduct(Long productId) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        product.setIsActive(false);
        product.setIsDeleted(true);

        productRepo.save(product);

        return "Product with id " + productId + " deleted successfully.";
    }

    public ProductResponseDTO updateProduct(Long productId,
            ProductRequestDTO requestDTO) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product = mapToEntity(requestDTO, product);

        Product updatedProduct = productRepo.save(product);

        return mapToDTO(updatedProduct);
    }

    private Product mapToEntity(ProductRequestDTO requestDTO) {

        return mapToEntity(requestDTO, new Product());
    }

    private Product mapToEntity(ProductRequestDTO requestDTO, Product product) {
        product.setName(requestDTO.getName());
        product.setDescription(requestDTO.getDescription());
        product.setPrice(requestDTO.getPrice());
        product.setQuantity(requestDTO.getQuantity());
        product.setBrand(requestDTO.getBrand());
        product.setSku(requestDTO.getSku());
        product.setRatings(requestDTO.getRatings());
        product.setImageUrl(requestDTO.getImageUrl());
         product.setUpdatedAt(LocalDateTime.now());


        if (requestDTO.getCategoryid() != null) {
            Category category = categoryRepo.findById(requestDTO.getCategoryid())
                    .orElseThrow(
                            () -> new RuntimeException("Category not found with id: " + requestDTO.getCategoryid()));
            product.setCategory(category);
        }

        return product;
    }

    private ProductResponseDTO mapToDTO(Product product) {

        ProductResponseDTO dto = new ProductResponseDTO();

        dto.setProductId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        dto.setBrand(product.getBrand());
        dto.setSku(product.getSku());
        dto.setRatings(product.getRatings());
        dto.setImageUrl(product.getImageUrl());
        dto.setCreatedAt(product.getCreatedAt());
        dto.setUpdatedAt(product.getUpdatedAt());

        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
        }

        return dto;
    }
}