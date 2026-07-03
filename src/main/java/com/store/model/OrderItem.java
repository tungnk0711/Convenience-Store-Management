package com.store.model;

/**
 * Represents one line item inside an order.
 */
public class OrderItem {
    private Product product;
    private int quantity;
    private double unitPrice;

    public OrderItem() {
    }

    public OrderItem(Product product, int quantity, double unitPrice) {
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getLineTotal() {
        // TODO: Students implement this
        return unitPrice * quantity;
    }
}