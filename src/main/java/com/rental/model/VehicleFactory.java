package com.rental.model;

/**
 * Factory: decides which subclass to create. The rest of the program only
 * deals with the parent type "Vehicle" (POLYMORPHISM).
 */
public final class VehicleFactory {

    private VehicleFactory() { }

    public static Vehicle create(VehicleRequest r) {
        if (r.type() == null) {
            throw new IllegalArgumentException("Vehicle type is required");
        }
        return switch (r.type().toUpperCase()) {
            case "CAR" -> new Car(r.brand(), r.model(), r.registrationNumber(), r.baseRatePerDay(),
                    r.seats() == null ? 5 : r.seats());
            case "JEEP" -> new Jeep(r.brand(), r.model(), r.registrationNumber(), r.baseRatePerDay(),
                    r.fourWheelDrive() != null && r.fourWheelDrive());
            case "BIKE" -> new Bike(r.brand(), r.model(), r.registrationNumber(), r.baseRatePerDay(),
                    r.engineCc() == null ? 150 : r.engineCc());
            default -> throw new IllegalArgumentException("Unknown vehicle type: " + r.type());
        };
    }
}
