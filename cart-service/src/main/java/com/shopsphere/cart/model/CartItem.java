package com.shopsphere.cart.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItem implements Serializable {
    private String productId;
    private String productName;
    private Integer quantity;
    private BigDecimal unitPrice;
    private String imageUrl;
}
