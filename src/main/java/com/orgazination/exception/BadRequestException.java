package com.orgazination.exception;


/**
 * Exception thrown when the client provides invalid input data.
 * Common use cases: invalid parameters, missing required fields, or business rule violations.
 */
public class BadRequestException extends RuntimeException {

    public BadRequestException() {
        super("Invalid request");
    }

    public BadRequestException(String message) {
        super(message);
    }

    public BadRequestException(String message, Throwable cause) {
        super(message, cause);
    }
}
