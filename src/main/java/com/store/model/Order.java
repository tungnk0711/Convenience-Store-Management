package com.store.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a customer order/cart and invoice metadata.
 */
public class Order {
    private String id;
    private LocalDateTime createdAt;
    private final List<OrderItem> items;

    public Order() {
        this.items = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
    }

    public Order(String id, LocalDateTime createdAt, List<OrderItem> items) {
        this.id = id;
        this.createdAt = createdAt;
        this.items = new ArrayList<>(items);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void addItem(OrderItem item) {
        // TODO: Students implement this
        items.add(item);
    }

    public void removeItemByProductId(String productId) {
        // TODO: Students implement this
    }

    public double getTotalAmount() {
        // TODO: Students implement this
        return items.stream().mapToDouble(OrderItem::getLineTotal).sum();
    }
}