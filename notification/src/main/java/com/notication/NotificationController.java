package com.notication;

import com.client.notification.NotificationRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Slf4j
@RequestMapping("/api/notification")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationRepository notificationRepository;

    @PostMapping("/sendNotification")
    public void sendNotification(@RequestBody NotificationRequest request) {
        NotificationModel newOne = NotificationModel.builder().customerId(request.customerId()).email(request.email()).message(request.message()).sender(request.sender()).build();
        notificationRepository.save(newOne);
        log.info("Notification has been created");


    }
}
