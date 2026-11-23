package com.springboot.controller;

import com.springboot.dto.ProductForm;
import com.springboot.entity.Product;
import com.springboot.exception.ProductNotFoundException;
import com.springboot.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    private ProductService productService;
    //desingning end points
    @PostMapping("/saveProduct")
    public Product saveProduct(@RequestBody Product product){
        return  productService.saveProduct(product);
    }
    //here it is created without entity and adding entinty to it
    @PostMapping("/saveProduct")
    public Product saveProduct(@RequestBody ProductForm productForm){
        Product product = new Product();
        product.setName(productForm.getName());
        product.setModel(productForm.getModel());
        product.setPrice(productForm.getPrice());
        product.setQuantity(productForm.getQuantity());
        return  productService.saveProduct(product);
    }
    @GetMapping("/getAllProducts")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }
    @GetMapping("/getProduct/{id}")
    public Product getProduct(@PathVariable Long id) throws ProductNotFoundException {
        return productService.getProduct(id);
    }

    @PutMapping("/updateProduct")
    public Product updateProduct(@RequestBody Product product){
        return productService.updateProduct(product);
    }

    @DeleteMapping("/deleteProduct/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

}

