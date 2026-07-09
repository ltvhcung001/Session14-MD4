package com.ecommerce.product.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private List<String> products = new ArrayList<>(Arrays.asList("Product 1", "Product 2", "Product 3"));

    @GetMapping
    public List<String> getProducts() {
        return products;
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteProduct(@PathVariable int id) {
        if (id > 0 && id <= products.size()) {
            products.remove(id - 1);
            return "Product deleted successfully";
        }
        return "Product not found";
    }
}
