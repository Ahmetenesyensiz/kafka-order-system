package com.ecommerce.notificationservice.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderPlacedEvent {
    private String orderNumber;
    private String customerName;
    private String customerEmail;
    private String productName;
    private String productCode;
    private Integer quantity;
    private BigDecimal totalAmount;
    private String status;
}
