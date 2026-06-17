package com.example.ecom_product_service.service;

import com.example.ecom_product_service.model.Product;
import com.example.ecom_product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepository repo;

    public Product checkProduct(Long productId){
        Optional<Product> prod = repo.findById(productId);
        return prod.get();
    }

    public String addProduct(Product product) {
        repo.save(product);
        return "Product Added";
    }
}
