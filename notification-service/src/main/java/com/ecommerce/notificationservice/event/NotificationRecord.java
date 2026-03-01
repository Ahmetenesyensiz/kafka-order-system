package com.ecommerce.notificationservice.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationRecord {
    private Long id;
    private String orderNumber;
    private String customerName;
    private String customerEmail;
    private String message;
    private String notificationType;
    private LocalDateTime sentAt;
}
