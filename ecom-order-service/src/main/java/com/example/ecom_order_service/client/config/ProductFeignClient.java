package com.example.ecom_order_service.client.config;

import com.example.ecom_order_service.exceptions.CustomeExceptionDecoder;
import feign.Logger;
import feign.Request;
import feign.RequestInterceptor;
import feign.Retryer;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.UUID;

@Configuration
public class ProductFeignClient {

    @Bean
    public Logger.Level feignProdLoggerLevel(){
//        return Logger.Level.BASIC;
        return Logger.Level.FULL;
    }

    @Bean
    public Request.Options options(){
        return new Request.Options(Duration.ofMillis(3000),Duration.ofMillis(5000),true);
    }

    @Bean
    public Retryer retryer(){
        return new Retryer.Default(1L,2L,3);
    }

    @Bean
    public RequestInterceptor requestInterceptor(){
        return requestTemplate -> {
            requestTemplate.header("x-correlation", UUID.randomUUID().toString());
        };
    }

    @Bean
    public ErrorDecoder errorDecoder(){
        return new CustomeExceptionDecoder();
    }
}
