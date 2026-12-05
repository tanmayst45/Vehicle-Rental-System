package com.rental.exception;

import java.time.LocalDateTime;

/** The JSON body sent to the browser whenever something goes wrong. */
public record ErrorResponse(LocalDateTime timestamp, int status, String error, String message) {
}
