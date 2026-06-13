package com.shopsphere.order.model;

public enum OrderStatus {
    PENDING, PAYMENT_PROCESSING, PAYMENT_CONFIRMED, PAYMENT_FAILED,
    PREPARING, SHIPPED, DELIVERED, CANCELLED
}
