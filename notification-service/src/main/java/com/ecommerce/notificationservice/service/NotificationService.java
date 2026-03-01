package com.ecommerce.notificationservice.service;

import com.ecommerce.notificationservice.event.NotificationRecord;
import com.ecommerce.notificationservice.event.OrderPlacedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Slf4j
public class NotificationService {

    private final List<NotificationRecord> notifications = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public void sendOrderConfirmation(OrderPlacedEvent event) {
        String message = "Order confirmed: " + event.getOrderNumber() + " for " + event.getCustomerName();

        NotificationRecord record = NotificationRecord.builder()
                .id(idGenerator.getAndIncrement())
                .orderNumber(event.getOrderNumber())
                .customerName(event.getCustomerName())
                .customerEmail(event.getCustomerEmail())
                .message(message)
                .notificationType("EMAIL")
                .sentAt(LocalDateTime.now())
                .build();

        notifications.add(record);
        log.info("EMAIL SENT to: {} for order: {}", event.getCustomerEmail(), event.getOrderNumber());
    }

    public List<NotificationRecord> getAllNotifications() {
        return new ArrayList<>(notifications);
    }
}
