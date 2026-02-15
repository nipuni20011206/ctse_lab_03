package com.sliit.product_service.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.sliit.product_service.entity.Product;
import com.sliit.product_service.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/products")
    public Product createProduct(@RequestBody Product product){
        return repository.save(product);
    }


    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable Long id){
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id){
        repository.deleteById(id);
    }



}


