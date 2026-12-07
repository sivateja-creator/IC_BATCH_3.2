package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {

    @GetMapping("/products")
    public String getAllProducts() {
        return "Displaying all products";
    }

    @GetMapping("/products/{id}")
    public String getProduct(@PathVariable int id) {
        return "Product ID: " + id;
    }

    @PostMapping("/products")
    public String addProduct(@RequestBody Product product) {
        return "Product Added Successfully: " + product.getName();
    }

    @PutMapping("/products/{id}")
    public String updateProduct(@PathVariable int id, @RequestBody Product product) {
        return "Product Updated Successfully. ID: " + id + ", Name: " + product.getName();
    }

    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable int id) {
        return "Product Deleted Successfully. ID: " + id;
    }
}