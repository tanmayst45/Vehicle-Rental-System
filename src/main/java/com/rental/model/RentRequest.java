package com.rental.model;

/** Data sent by the "Rent" form. */
public record RentRequest(Long vehicleId, String customerName, String customerPhone, int days) {
}
