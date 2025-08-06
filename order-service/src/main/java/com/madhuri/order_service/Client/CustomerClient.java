package com.madhuri.order_service.Client;

import com.madhuri.order_service.dto.Customer;
import com.madhuri.order_service.dto.CustomerResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerClient {

    @GetMapping("/customers/{id}")
    CustomerResponse getById(@PathVariable("id") String id);
}

