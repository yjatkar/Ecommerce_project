package com.example.ecommerce_project.Model;

import com.example.ecommerce_project.Dtos.FakeStoreProductDto;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter //as we are using lombok we can directly implement getter and setter
@Entity
public class Product {
    @Id
    private long id;
    private String title;
    private Double price;
    @ManyToOne
    private  Category category;
    private String description;
    private String image;


}
