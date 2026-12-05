package com.rental.exception;

import org.springframework.http.HttpStatus;

/** Thrown when the user sends wrong / missing data (400). */
public class InvalidInputException extends RentalSystemException {
    public InvalidInputException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }
}
