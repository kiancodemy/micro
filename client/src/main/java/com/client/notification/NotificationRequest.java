package com.client.notification;

public record NotificationRequest(
         String message,
         String email,
         Long customerId,
         String sender) {
}
