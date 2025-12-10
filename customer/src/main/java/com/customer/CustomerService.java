package com.customer;

import com.client.fraud.FraudClients;
import com.client.fraud.FraudResponse;
import com.client.notification.NotificationClient;
import com.client.notification.NotificationRequest;
import com.customer.DTO.CustomerRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;

    private final FraudClients fraudClients;
    private final NotificationClient notificationClient;

    public void registerNewUser(CustomerRequest customerRequest) {
        Customer customer = Customer.builder().email(customerRequest.email()).firstName(customerRequest.firstName()).lastName(customerRequest.lastName()).build();
        customerRepository.save(customer);
        FraudResponse fraudCheckModel=fraudClients.fraudChecker(customer.getId());
        if (fraudCheckModel.isFraud()){
            throw new RuntimeException("Customer has fraud info ");

        }
        log.info("customer has no criminal record");
        notificationClient.sendNotification(new NotificationRequest(String.format("it is send by %s",customer.getFirstName()),customer.getEmail(),customer.getId(),customer.getFirstName()));
        log.info("customer has registered a new user");



    }
}
