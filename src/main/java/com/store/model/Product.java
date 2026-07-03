package com.store.model;

/**
 * Base abstract product model used by all product types.
 */
public abstract class Product {
    private String id;
    private String name;
    private double basePrice;
    private int quantity;

    protected Product() {
    }

    protected Product(String id, String name, double basePrice, int quantity) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Calculates selling price based on product-specific rules.
     */
    public abstract double calculateSellingPrice();
}