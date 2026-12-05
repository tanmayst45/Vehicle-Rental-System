package com.rental.exception;

import org.springframework.http.HttpStatus;

/** Thrown when a vehicle / rental id does not exist (404). */
public class ResourceNotFoundException extends RentalSystemException {
    public ResourceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
