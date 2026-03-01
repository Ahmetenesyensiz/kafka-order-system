package com.ecommerce.notificationservice.controller;

import com.ecommerce.notificationservice.event.NotificationRecord;
import com.ecommerce.notificationservice.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@Tag(name = "Notification Controller", description = "Notification management endpoints")
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping
    @Operation(summary = "Get all notifications", description = "Retrieves all sent notifications from memory")
    public ResponseEntity<List<NotificationRecord>> getAllNotifications() {
        List<NotificationRecord> notifications = notificationService.getAllNotifications();
        return ResponseEntity.ok(notifications);
    }
}
