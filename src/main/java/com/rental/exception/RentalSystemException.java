package com.rental.exception;

import org.springframework.http.HttpStatus;

/**
 * Base class of all our custom exceptions (INHERITANCE + ABSTRACTION).
 * Each child decides which HTTP status it represents.
 */
public abstract class RentalSystemException extends RuntimeException {

    private final HttpStatus status;

    protected RentalSystemException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
