package com.rental.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/** INHERITANCE: Car IS-A Vehicle. 10% discount for rentals of 7+ days. */
@Entity
@DiscriminatorValue("CAR")
public class Car extends Vehicle {

    private Integer seats;

    protected Car() { }

    public Car(String brand, String model, String registrationNumber, double baseRatePerDay, int seats) {
        super(brand, model, registrationNumber, baseRatePerDay);
        this.seats = seats;
    }

    public Integer getSeats() { return seats; }
    public void setSeats(Integer seats) { this.seats = seats; }

    @Override
    public String getType() { return "Car"; }

    @Override
    public double calculateRent(int days) {
        double total = getBaseRatePerDay() * days;
        if (days >= 7) {
            total *= 0.90;               // weekly discount
        }
        return total;
    }
}
