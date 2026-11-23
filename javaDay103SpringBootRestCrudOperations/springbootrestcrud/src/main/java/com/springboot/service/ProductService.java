package com.springboot.service;

import com.springboot.entity.Product;
import com.springboot.exception.ProductNotFoundException;
import com.springboot.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    //all crud operations done here to enable transactions we have write Annotation in main class
    @Transactional // exception will take care if there is any error it will rollback
    public Product saveProduct(Product product){
        return  productRepository.save(product);
    }
    @Transactional
    public Product updateProduct(Product product){
        return  productRepository.save(product);
    }
    @Transactional
    public void deleteProduct(Long id){
         productRepository.deleteById(id);
    }
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    public Product getProduct(Long id) throws ProductNotFoundException {
        //findbyid uses directly Optional<> thats why we used get()if there is no id that we are searching Optional<Empty>
        Optional<Product> optProduct = productRepository.findById(id);
        if(optProduct.isPresent()) return optProduct.get();
        log.error("Product is not found");
        throw new ProductNotFoundException("Product is Not Found");
    }
}
