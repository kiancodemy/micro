package com.customer.DTO;

public record CustomerRequest(
        String firstName,
        String lastName,
        String email

) {
}