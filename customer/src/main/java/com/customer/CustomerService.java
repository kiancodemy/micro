package com.customer;

import com.customer.DTO.CustomerRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;

    public void registerNewUser(CustomerRequest customerRequest) {
        Customer customer = Customer.builder().email(customerRequest.email()).firstName(customerRequest.firstName()).lastName(customerRequest.lastName()).build();
        customerRepository.save(customer);
    }
}
