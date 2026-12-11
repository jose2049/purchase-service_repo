package com.example.purchaseservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "cat-service-2", url = "http://localhost:8080")
public interface CatalogClient {
    //Here is where I describe how to call the other microservice
    @GetMapping("products/{id}")
    String getProductById(@PathVariable("id") Long id);
}
