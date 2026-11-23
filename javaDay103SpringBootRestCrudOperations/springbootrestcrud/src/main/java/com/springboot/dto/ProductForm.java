package com.springboot.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductForm {
    private Long id;
    private String name;
    private Double price;
    private Long quantity;
    private String model;     //phone,laptop
}
