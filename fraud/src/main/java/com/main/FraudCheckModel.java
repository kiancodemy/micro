package com.main;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Builder
@Getter
@AllArgsConstructor
@Entity
@NoArgsConstructor
@Setter
public class FraudCheckModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private Long customerId;
    private boolean isFraud;
    private LocalDate createDate;

    @PrePersist
    public void prePersist() {
        this.createDate = LocalDate.now();
    }
}
