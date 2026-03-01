package com.ecommerce.notificationservice.consumer;

import com.ecommerce.notificationservice.event.OrderPlacedEvent;
import com.ecommerce.notificationservice.service.NotificationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderNotificationConsumer {

    private final NotificationService notificationService;
    private final ObjectMapper objectMapper;

    public OrderNotificationConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    @KafkaListener(topics = "order-placed", groupId = "notification-group")
    public void consumeOrderPlacedEvent(String message) {
        try {
            log.info("Received message from Kafka: {}", message);
            OrderPlacedEvent event = objectMapper.readValue(message, OrderPlacedEvent.class);
            notificationService.sendOrderConfirmation(event);
            log.info("Successfully processed notification for order: {}", event.getOrderNumber());
        } catch (Exception e) {
            log.error("Error processing Kafka message: {}", e.getMessage(), e);
        }
    }
}
