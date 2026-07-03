package com.store.exception;

/**
 * Thrown when a requested product id does not exist.
 */
public class ProductNotFoundException extends BaseStoreException {
    public ProductNotFoundException(String message) {
        super(message);
    }
}