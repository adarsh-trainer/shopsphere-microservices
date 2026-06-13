package com.shopsphere.order.kafka;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class PaymentEvent {
    private String orderId;
    private String paymentId;
    private String status; // SUCCESS or FAILED
}
