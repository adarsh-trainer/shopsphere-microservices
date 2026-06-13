package com.shopsphere.notification.kafka;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data @NoArgsConstructor @AllArgsConstructor
public class OrderEvent {
    private String orderId;
    private String userId;
    private BigDecimal totalAmount;
    private LocalDateTime timestamp;
}
