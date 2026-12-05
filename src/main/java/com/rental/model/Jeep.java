package com.rental.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/** INHERITANCE: Jeep IS-A Vehicle. Adds a flat Rs.500 off-road cleaning fee. */
@Entity
@DiscriminatorValue("JEEP")
public class Jeep extends Vehicle {

    private static final double OFFROAD_FEE = 500;

    private Boolean fourWheelDrive;

    protected Jeep() { }

    public Jeep(String brand, String model, String registrationNumber, double baseRatePerDay, boolean fourWheelDrive) {
        super(brand, model, registrationNumber, baseRatePerDay);
        this.fourWheelDrive = fourWheelDrive;
    }

    public Boolean getFourWheelDrive() { return fourWheelDrive; }
    public void setFourWheelDrive(Boolean fourWheelDrive) { this.fourWheelDrive = fourWheelDrive; }

    @Override
    public String getType() { return "Jeep"; }

    @Override
    public double calculateRent(int days) {
        return getBaseRatePerDay() * days + OFFROAD_FEE;
    }
}
