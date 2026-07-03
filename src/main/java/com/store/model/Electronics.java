package com.store.model;

/**
 * Product subtype for electronics with warranty metadata.
 */
public class Electronics extends Product {
    private int warrantyMonths;

    public Electronics() {
        super();
    }

    public Electronics(String id, String name, double basePrice, int quantity, int warrantyMonths) {
        super(id, name, basePrice, quantity);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double calculateSellingPrice() {
        // TODO: Students implement this
        return getBasePrice();
    }
}