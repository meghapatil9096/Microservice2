package com.example.ecom_order_service.exceptions;

import feign.Response;
import feign.codec.ErrorDecoder;

public class CustomeExceptionDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {
        if(response.status()==404){
            return new RuntimeException("Product Not Pound");
        }
        return new RuntimeException("Generic Error : "+response.status());
    }
}
