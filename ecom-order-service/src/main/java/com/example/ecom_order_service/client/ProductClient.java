package com.example.ecom_order_service.client;

import com.example.ecom_order_service.client.config.ProductFeignClient;
import com.example.ecom_order_service.dto.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ecom-product-service",
        configuration = ProductFeignClient.class)
public interface ProductClient {
    @GetMapping("/product/{productId}")
    Product getProduct(@PathVariable Long productId);

    @PostMapping("/product")
    String updateProduct(@RequestBody Product product);
}
