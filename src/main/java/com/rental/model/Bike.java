package com.rental.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/** INHERITANCE: Bike IS-A Vehicle. 5% discount for rentals of 3+ days. */
@Entity
@DiscriminatorValue("BIKE")
public class Bike extends Vehicle {

    private Integer engineCc;

    protected Bike() { }

    public Bike(String brand, String model, String registrationNumber, double baseRatePerDay, int engineCc) {
        super(brand, model, registrationNumber, baseRatePerDay);
        this.engineCc = engineCc;
    }

    public Integer getEngineCc() { return engineCc; }
    public void setEngineCc(Integer engineCc) { this.engineCc = engineCc; }

    @Override
    public String getType() { return "Bike"; }

    @Override
    public double calculateRent(int days) {
        double total = getBaseRatePerDay() * days;
        if (days >= 3) {
            total *= 0.95;
        }
        return total;
    }
}
