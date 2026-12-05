package com.rental.model;

/** Data sent by the "Add Vehicle" form. */
public record VehicleRequest(
        String type,
        String brand,
        String model,
        String registrationNumber,
        double baseRatePerDay,
        Integer seats,
        Boolean fourWheelDrive,
        Integer engineCc) {
}
