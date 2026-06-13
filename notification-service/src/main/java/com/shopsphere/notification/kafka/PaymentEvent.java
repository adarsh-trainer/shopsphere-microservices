package com.shopsphere.notification.kafka;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class PaymentEvent {
    private String orderId;
    private String paymentId;
    private String status;
}
