package com.store.exception;

/**
 * Thrown when checkout quantity exceeds available inventory.
 */
public class InsufficientStockException extends BaseStoreException {
    public InsufficientStockException(String message) {
        super(message);
    }
}