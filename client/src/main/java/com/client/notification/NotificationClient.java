package com.client.notification;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value="notification")
public interface NotificationClient
{
    @PostMapping("/api/notification/sendNotification")
    void sendNotification(@RequestBody NotificationRequest request);

}
