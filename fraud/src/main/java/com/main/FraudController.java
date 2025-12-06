package com.main;

import com.main.DTO.FraudResponse;
import jakarta.persistence.PostRemove;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("/api/fraud")
@RequiredArgsConstructor
public class FraudController {
    private final FraudService fraudService;

    @GetMapping("/{id}")
    public FraudResponse fraudChecker(@PathVariable("id") Long id) {
        boolean isFraud = fraudService.isFraud(id);
        log.info("fraud check for customer {}", id);
        return new FraudResponse(isFraud);
    }

}
