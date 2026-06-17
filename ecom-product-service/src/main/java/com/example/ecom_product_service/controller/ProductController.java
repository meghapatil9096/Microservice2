package com.example.ecom_product_service.controller;

import com.example.ecom_product_service.model.Product;
import com.example.ecom_product_service.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/{productId}")
    public Product checkProduct(@PathVariable Long productId){
        return service.checkProduct(productId);
    }

    @PostMapping
    public String addProduct(@RequestBody Product product){
        return service.addProduct(product);
    }

}
