package com.shopsphere.cart.service;

import com.shopsphere.cart.model.CartItem;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class CartService {
    private static final long TTL_HOURS = 24;
    private final RedisTemplate<String, Object> redisTemplate;

    public CartService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    private String key(String userId) {
        return "cart:" + userId;
    }

    public List<CartItem> getCart(String userId) {
        Object value = redisTemplate.opsForValue().get(key(userId));
        if (value instanceof List<?>) {
            List<?> raw = (List<?>) value;
            List<CartItem> items = new ArrayList<>();
            for (Object o : raw) {
                if (o instanceof CartItem item) {
                    items.add(item);
                }
            }
            return items;
        }
        return new ArrayList<>();
    }

    public List<CartItem> addItem(String userId, CartItem item) {
        List<CartItem> items = getCart(userId);
        boolean updated = false;
        for (CartItem existing : items) {
            if (existing.getProductId().equals(item.getProductId())) {
                existing.setQuantity(existing.getQuantity() + item.getQuantity());
                updated = true;
                break;
            }
        }
        if (!updated) {
            items.add(item);
        }
        redisTemplate.opsForValue().set(key(userId), items, TTL_HOURS, TimeUnit.HOURS);
        return items;
    }

    public List<CartItem> removeItem(String userId, String productId) {
        List<CartItem> items = getCart(userId);
        items.removeIf(item -> item.getProductId().equals(productId));
        redisTemplate.opsForValue().set(key(userId), items, TTL_HOURS, TimeUnit.HOURS);
        return items;
    }

    public void clearCart(String userId) {
        redisTemplate.delete(key(userId));
    }
}
