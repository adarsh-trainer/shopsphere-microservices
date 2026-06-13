package com.shopsphere.cart.controller;

import com.shopsphere.cart.model.CartItem;
import com.shopsphere.cart.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getCart(@RequestHeader(value = "X-User-Id", defaultValue = "demo-user") String userId) {
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @PostMapping
    public ResponseEntity<List<CartItem>> addItem(
            @RequestHeader(value = "X-User-Id", defaultValue = "demo-user") String userId,
            @RequestBody CartItem item) {
        return ResponseEntity.ok(cartService.addItem(userId, item));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<List<CartItem>> removeItem(
            @RequestHeader(value = "X-User-Id", defaultValue = "demo-user") String userId,
            @PathVariable String productId) {
        return ResponseEntity.ok(cartService.removeItem(userId, productId));
    }

    @DeleteMapping
    public ResponseEntity<Void> clearCart(@RequestHeader(value = "X-User-Id", defaultValue = "demo-user") String userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}
