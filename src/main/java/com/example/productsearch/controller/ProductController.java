package com.example.productsearch.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.productsearch.model.Product;
import com.example.productsearch.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductRepository repository;

    // ✅ POST (Insert data)
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return repository.save(product);
    }

    // ✅ GET ALL
    @GetMapping
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // ✅ CATEGORY SEARCH
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return repository.findByCategory(category);
    }

    // ✅ PRICE FILTER
    @GetMapping("/filter")
    public List<Product> filterByPrice(@RequestParam double min,
                                       @RequestParam double max) {
        return repository.findByPriceBetween(min, max);
    }

    // ✅ SORTED
    @GetMapping("/sorted")
    public List<Product> sortedProducts() {
        return repository.findAllSortedByPrice();
    }

    // ✅ EXPENSIVE PRODUCTS
    @GetMapping("/expensive/{price}")
    public List<Product> expensiveProducts(@PathVariable double price) {
        return repository.findExpensiveProducts(price);
    }
}
