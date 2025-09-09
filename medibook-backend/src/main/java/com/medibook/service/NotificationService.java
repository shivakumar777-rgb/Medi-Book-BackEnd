// src/main/java/com/medibook/service/NotificationService.java
package com.medibook.service;

import com.medibook.model.Notification;
import com.medibook.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }

    public Notification addNotification(String message) {
        Notification n = new Notification();
        n.setMessage(message);
        return repo.save(n);
    }

    public List<Notification> getAllNotifications() {
        return repo.findAll();
    }
}
