// backend/src/main/java/com/example/backend/controller/ProductController.java
package com.example.backend.controller;

import com.example.backend.model.Product;
import com.example.backend.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) { this.repository = repository; }

    @GetMapping
    public List<Product> getAllProducts() { return repository.findAll(); }

    @PostMapping
    public Product addProduct(@RequestBody Product product) { return repository.save(product); }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) { repository.deleteById(id); }
}