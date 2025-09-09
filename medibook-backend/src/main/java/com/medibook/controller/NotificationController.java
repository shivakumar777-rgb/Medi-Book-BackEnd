// src/main/java/com/medibook/controller/NotificationController.java
package com.medibook.controller;

import com.medibook.model.Notification;
import com.medibook.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "http://localhost:5173")
public class NotificationController {

    private final NotificationService service;

    @Autowired
    public NotificationController(NotificationService service) {
        this.service = service;
    }

    // Send notification
    @PostMapping("/send")
    public Notification sendNotification(@RequestBody Notification notification) {
        return service.addNotification(notification.getMessage());
    }

    // Get all notifications
    @GetMapping
    public List<Notification> getAll() {
        return service.getAllNotifications();
    }
}
