package com.store.model;

/**
 * Contract for product types that support discounting.
 */
public interface IDiscountable {
    void applyDiscount(double percentage);
}