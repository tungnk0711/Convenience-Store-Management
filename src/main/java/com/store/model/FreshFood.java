package com.store.model;

import java.time.LocalDate;

/**
 * Product subtype for fresh food with expiry handling.
 */
public class FreshFood extends Product implements IDiscountable {
    private LocalDate expiryDate;
    private double discountPercentage;

    public FreshFood() {
        super();
    }

    public FreshFood(String id, String name, double basePrice, int quantity, LocalDate expiryDate) {
        super(id, name, basePrice, quantity);
        this.expiryDate = expiryDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    @Override
    public void applyDiscount(double percentage) {
        // TODO: Students implement this
        this.discountPercentage = percentage;
    }

    @Override
    public double calculateSellingPrice() {
        // TODO: Students implement this
        return getBasePrice();
    }
}