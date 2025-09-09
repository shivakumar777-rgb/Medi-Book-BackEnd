// src/main/java/com/medibook/repository/NotificationRepository.java
package com.medibook.repository;

import com.medibook.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
