package com.example.ecommerce.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Category extends BaseClass {

    private String name;

    private String description;

    private String imageUrl;

    @OneToMany(mappedBy = "category")
    List<Product> products;

}
