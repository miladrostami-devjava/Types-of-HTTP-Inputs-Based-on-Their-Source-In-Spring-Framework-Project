package com.orgazination.exception;


/**
 * Exception thrown when a requested entity is not found in the system.
 * This is commonly used in Service layer when querying User, Organization, Department, or Permission.
 */
public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException() {
        super("Requested entity not found");
    }

    public EntityNotFoundException(String message) {
        super(message);
    }

    public EntityNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
