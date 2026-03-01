package com.ecommerce.orderservice.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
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
