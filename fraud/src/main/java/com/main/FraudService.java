package com.main;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FraudService {
    private final FraudRepository fraudRepository;

    public boolean isFraud(Long customerId) {
        FraudCheckModel fraudCheckModel=FraudCheckModel.builder().customerId(customerId).isFraud(false).build();
        fraudRepository.save(fraudCheckModel);
        return false;
    }

}
