package com.shopsphere.order.service;

import com.shopsphere.order.dto.OrderItemRequest;
import com.shopsphere.order.dto.OrderRequest;
import com.shopsphere.order.kafka.OrderEvent;
import com.shopsphere.order.kafka.PaymentEvent;
import com.shopsphere.order.model.*;
import com.shopsphere.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    @Transactional
    public Order createOrder(OrderRequest request, String userId) {
        BigDecimal total = request.getItems().stream()
            .map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
            .userId(userId)
            .status(OrderStatus.PENDING)
            .totalAmount(total)
            .shippingAddress(request.getShippingAddress())
            .createdAt(LocalDateTime.now())
            .build();

        Order saved = orderRepository.save(order);

        List<OrderItem> items = request.getItems().stream().map(i ->
            OrderItem.builder()
                .order(saved)
                .productId(i.getProductId())
                .productName(i.getProductName())
                .quantity(i.getQuantity())
                .unitPrice(i.getUnitPrice())
                .build()
        ).collect(Collectors.toList());

        saved.setItems(items);
        orderRepository.save(saved);

        // Publish to Kafka
        OrderEvent event = OrderEvent.builder()
            .orderId(saved.getId())
            .userId(userId)
            .totalAmount(total)
            .shippingAddress(request.getShippingAddress())
            .timestamp(LocalDateTime.now())
            .items(request.getItems().stream().map(i ->
                new OrderEvent.OrderItemDto(i.getProductId(), i.getProductName(), i.getQuantity(), i.getUnitPrice())
            ).collect(Collectors.toList()))
            .build();

        kafkaTemplate.send("order-placed", saved.getId(), event);
        log.info("Order created and event published: {}", saved.getId());
        return saved;
    }

    @KafkaListener(topics = "payment-confirmed", groupId = "order-group")
    public void handlePaymentConfirmed(PaymentEvent event) {
        log.info("Payment confirmed for order: {}", event.getOrderId());
        orderRepository.findById(event.getOrderId()).ifPresent(order -> {
            order.setStatus(OrderStatus.PAYMENT_CONFIRMED);
            order.setUpdatedAt(LocalDateTime.now());
            orderRepository.save(order);
        });
    }

    @KafkaListener(topics = "payment-failed", groupId = "order-group")
    public void handlePaymentFailed(PaymentEvent event) {
        log.warn("Payment failed for order: {}", event.getOrderId());
        orderRepository.findById(event.getOrderId()).ifPresent(order -> {
            order.setStatus(OrderStatus.PAYMENT_FAILED);
            order.setUpdatedAt(LocalDateTime.now());
            orderRepository.save(order);
        });
    }

    public List<Order> getOrdersByUser(String userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public Order getOrderById(String id) {
        return orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found: " + id));
    }
}
