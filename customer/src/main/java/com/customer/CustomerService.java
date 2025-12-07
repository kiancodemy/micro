package com.customer;

import com.customer.DTO.CustomerRequest;
import com.customer.DTO.FraudResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private  final RestTemplate restTemplate;

    public void registerNewUser(CustomerRequest customerRequest) {
        Customer customer = Customer.builder().email(customerRequest.email()).firstName(customerRequest.firstName()).lastName(customerRequest.lastName()).build();
        Customer newCustomer=customerRepository.save(customer);
        FraudResponse fraudCheckModel=restTemplate.getForObject("http://FRAUD/api/fraud/{id}",FraudResponse.class,newCustomer.getId());
        if (fraudCheckModel.isFraud()){
            throw new RuntimeException("Customer has fraud info ");

        }
        log.info("customer has no criminal record");


    }
}
