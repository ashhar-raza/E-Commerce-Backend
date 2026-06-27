package com.example.ecommerce.dtos;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class CategoryResponseDTO {

    private Long categoryId;

    private String name;
    
    private String description;;
     
    private String imageUrl;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
    
}
