package com.example.ecommerce.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data  
public class CategoryRequestDTO {

    @NotNull(message = "Category name cannot be null")
    private String name;

    @NotNull(message = "Category description cannot null")
    private String description;

    private String imageUrl;
}
