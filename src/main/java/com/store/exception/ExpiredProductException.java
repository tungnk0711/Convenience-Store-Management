package com.store.exception;

/**
 * Thrown when an expired product is used in a forbidden operation.
 */
public class ExpiredProductException extends BaseStoreException {
    public ExpiredProductException(String message) {
        super(message);
    }
}