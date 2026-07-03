package com.store.exception;

/**
 * Base checked exception for store domain errors.
 */
public class BaseStoreException extends Exception {
    public BaseStoreException(String message) {
        super(message);
    }

    public BaseStoreException(String message, Throwable cause) {
        super(message, cause);
    }
}