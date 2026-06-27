package com.example.ecommerce.dtos;


import java.time.LocalDateTime;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter

public class ProductResponseDTO {
    
    private Long productId;

    private String name;

    private String description;

    private Double price;

    private Integer quantity;

    private String brand;

    private String sku;

    private Double ratings;

    private String imageUrl;
    
    private Long categoryId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
