package com.notication;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import java.time.LocalDate;

@Builder
@Entity
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor

public class NotificationModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String message;
    private String email;
    private Long customerId;
    private String sender;
    private LocalDate created;

    @PrePersist
    public void prePersist() {
        this.created = LocalDate.now();
    }
}
