package com.virtusa.notification_service.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    @PostMapping
    public String sendNotification(@RequestBody String message) {

        System.out.println("Notification Received: " + message);

        return "Notification Sent Successfully";
    }
}