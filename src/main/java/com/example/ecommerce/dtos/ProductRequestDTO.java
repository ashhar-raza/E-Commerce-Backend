package com.example.ecommerce.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class ProductRequestDTO {
    

    @NotNull(message = "Product name cannot be null")
    private String name;

    @NotNull(message = "Product description cannot be null")
    private String description;

    private Double price;

    private Integer quantity;

    private String brand;

    private String sku;

    private Double ratings;

    
    private String imageUrl;
    
    @NotNull(message = "Category ID cannot be null")
    private Long categoryid;

}
