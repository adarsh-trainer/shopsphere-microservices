package com.shopsphere.order.dto;

import lombok.Data;

@Data
public class OrderItemRequest {
    private String productId;
    private String productName;
    private Integer quantity;
    private java.math.BigDecimal unitPrice;
}
