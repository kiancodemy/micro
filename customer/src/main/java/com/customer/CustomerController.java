package com.customer;

import com.customer.DTO.CustomerRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;


    @PostMapping("/register")
    public void NewCustomer(@RequestBody CustomerRequest customerRequest) {
        log.info("New Customer Request is {}", customerRequest);
        customerService.registerNewUser(customerRequest);

    }
}
