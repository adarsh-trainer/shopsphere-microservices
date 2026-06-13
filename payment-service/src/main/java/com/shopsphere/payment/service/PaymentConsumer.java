package com.shopsphere.payment.service;

import com.shopsphere.payment.kafka.OrderEvent;
import com.shopsphere.payment.kafka.PaymentEvent;
import com.shopsphere.payment.model.Payment;
import com.shopsphere.payment.model.PaymentStatus;
import com.shopsphere.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentConsumer {

    private final PaymentRepository paymentRepository;
    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    @KafkaListener(topics = "order-placed", groupId = "payment-group")
    public void handleOrderPlaced(OrderEvent event) {
        Payment payment = Payment.builder()
            .orderId(event.getOrderId())
            .userId(event.getUserId())
            .amount(event.getTotalAmount())
            .status(PaymentStatus.SUCCESS)
            .transactionId("TXN-" + event.getOrderId())
            .build();

        Payment saved = paymentRepository.save(payment);

        PaymentEvent response = PaymentEvent.builder()
            .orderId(event.getOrderId())
            .paymentId(saved.getId())
            .status("SUCCESS")
            .build();

        kafkaTemplate.send("payment-confirmed", event.getOrderId(), response);
        log.info("Payment processed successfully for orderId={}", event.getOrderId());
    }
}
