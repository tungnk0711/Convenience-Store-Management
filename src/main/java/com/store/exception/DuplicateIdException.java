package com.store.exception;

/**
 * Thrown when trying to create an entity with an existing id.
 */
public class DuplicateIdException extends BaseStoreException {
    public DuplicateIdException(String message) {
        super(message);
    }
}