package com.example.ecom_order_service.controller;

import com.example.ecom_order_service.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/{productId}")
    public String placeOrder(@PathVariable Long productId){
        return service.placeOrder(productId);
    }
}
