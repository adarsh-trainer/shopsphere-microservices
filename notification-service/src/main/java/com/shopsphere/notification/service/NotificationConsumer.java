package com.shopsphere.notification.service;

import com.shopsphere.notification.kafka.OrderEvent;
import com.shopsphere.notification.kafka.PaymentEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationConsumer {

    @KafkaListener(topics = "order-placed", groupId = "notification-group")
    public void handleOrderPlaced(OrderEvent event) {
        log.info("Notification: order placed for orderId={}, userId={}, totalAmount={}", event.getOrderId(), event.getUserId(), event.getTotalAmount());
    }

    @KafkaListener(topics = "payment-confirmed", groupId = "notification-group")
    public void handlePaymentConfirmed(PaymentEvent event) {
        log.info("Notification: payment confirmed for orderId={}, paymentId={}", event.getOrderId(), event.getPaymentId());
    }

    @KafkaListener(topics = "payment-failed", groupId = "notification-group")
    public void handlePaymentFailed(PaymentEvent event) {
        log.warn("Notification: payment failed for orderId={}, paymentId={}", event.getOrderId(), event.getPaymentId());
    }
}
