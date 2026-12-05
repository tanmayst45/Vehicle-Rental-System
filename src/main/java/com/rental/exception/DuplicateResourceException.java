package com.rental.exception;

import org.springframework.http.HttpStatus;

/** Thrown when a vehicle with the same registration number already exists (409). */
public class DuplicateResourceException extends RentalSystemException {
    public DuplicateResourceException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
