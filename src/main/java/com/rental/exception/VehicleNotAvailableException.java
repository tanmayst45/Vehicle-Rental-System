package com.rental.exception;

import org.springframework.http.HttpStatus;

/** Thrown when someone tries to rent a vehicle that is already rented (409). */
public class VehicleNotAvailableException extends RentalSystemException {
    public VehicleNotAvailableException(String vehicleName) {
        super(vehicleName + " is already rented out", HttpStatus.CONFLICT);
    }
}
