package com.client.fraud;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "fraud")
public interface FraudClients {

    @GetMapping("/api/fraud/{id}")
    FraudResponse fraudChecker(@PathVariable("id") Long id);
}
