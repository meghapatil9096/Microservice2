package com.example.ecom_order_service.service;

import com.example.ecom_order_service.client.ProductClient;
import com.example.ecom_order_service.dto.Product;
import com.example.ecom_order_service.exceptions.MyCustomRuntimeException;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;
import com.example.ecom_order_service.kafka.OrderPlacedEvent;
import com.example.ecom_order_service.kafka.OrderProducer;
import java.util.UUID;

@Service
public class OrderService {

    private final ProductClient productClient;
    private final RestTemplate restTemplate;
    private final RestClient restClient;
    private final OrderProducer orderProducer;

    public OrderService(ProductClient productClient, RestTemplate restTemplate, RestClient restClient, OrderProducer orderProducer) {
        this.productClient = productClient;
        this.restTemplate = restTemplate;
        this.restClient = restClient;
        this.orderProducer = orderProducer;
    }



    public String placeOrder(Long productId) {

        Product product = productClient.getProduct(productId);

        int quantity = product.getQuantity();

        if (quantity <= 0) {
            return "Product out of stock";
        }

        updateProduct(product);

        OrderPlacedEvent event = new OrderPlacedEvent(
                UUID.randomUUID().toString(),
                product.getProductId(),
                1,
                "PLACED"
        );

        orderProducer.sendOrderEvent(event);

        return "Order Placed Successfully";
    }

    private void updateProduct(Product product) {
        product.setQuantity(product.getQuantity()-1);
        productClient.updateProduct(product);

//        restClient.post().uri("http://localhost:8081/product")
//                .body(product)
//                .retrieve()
//                .toBodilessEntity();
    }
}
