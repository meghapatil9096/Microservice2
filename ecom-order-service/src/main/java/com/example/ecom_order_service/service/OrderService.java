package com.example.ecom_order_service.service;

import com.example.ecom_order_service.client.ProductClient;
import com.example.ecom_order_service.dto.Product;
import com.example.ecom_order_service.exceptions.MyCustomRuntimeException;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private final ProductClient productClient;
    private final RestTemplate restTemplate;
    private final RestClient restClient;

    public OrderService(ProductClient productClient, RestTemplate restTemplate, RestClient restClient) {
        this.productClient = productClient;
        this.restTemplate = restTemplate;
        this.restClient = restClient;
    }


    public String placeOrder(Long productId){
//        RestTemplate
//        String response = restTemplate.getForObject("http://localhost:8081/product/"+productId, String.class);

//        RestClient
     /*   ResponseEntity<Product> entity = restClient.get()
                .uri("http://localhost:8081/product/{productId}",productId)
                .retrieve()
                .toEntity(Product.class);
    */

        //onStatus Example
       /* ResponseEntity<Product> entity = restClient.get()
                .uri("http://localhost:8081/product/{productId}",productId)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,((request, response) -> {
                    throw new MyCustomRuntimeException(response.getStatusCode(),response.getHeaders());
                }))
                .toEntity(Product.class);

        */

    /*  Object exchange =  restClient.get()
                .uri("http://localhost:8081/product/{productId}",productId)
                .exchange((clientRequest, clientResponse) -> {
                    if (clientResponse.getStatusCode().is4xxClientError()){
                        throw new MyCustomRuntimeException(clientResponse.getStatusCode(),clientResponse.getHeaders());
                    } else {
                        return clientResponse.getBody();
                    }
                });
     */
     /* updateProduct(entity.getBody());
        return entity.getBody()!=null && entity.getBody().getQuantity()>0?
                "Order Placed Successfully" :
                "Product out of stack";

        */

        Product product = productClient.getProduct(productId);
        int quantity = product.getQuantity();
        updateProduct(product);
        return quantity>0?
                "Order Placed Successfully" :
                "Product out of stack";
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
