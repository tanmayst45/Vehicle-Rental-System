package com.rental.model;

import jakarta.persistence.*;

/**
 * ABSTRACTION     : abstract class - you can never create a plain "Vehicle".
 * ENCAPSULATION   : all fields are private, accessed only via getters/setters.
 * INHERITANCE     : Car, Jeep and Bike extend this class.
 * POLYMORPHISM    : calculateRent() / getType() are overridden by every subclass.
 */
@Entity
@Table(name = "vehicles")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "vehicle_type", discriminatorType = DiscriminatorType.STRING)
public abstract class Vehicle implements Rentable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;
    private String registrationNumber;
    private double baseRatePerDay;
    private boolean available = true;

    protected Vehicle() { }   // needed by JPA

    protected Vehicle(String brand, String model, String registrationNumber, double baseRatePerDay) {
        this.brand = brand;
        this.model = model;
        this.registrationNumber = registrationNumber;
        setBaseRatePerDay(baseRatePerDay);
    }

    // ----- abstract methods: every subclass MUST implement these -----
    public abstract String getType();

    @Override
    public abstract double calculateRent(int days);

    // ----- getters & setters (encapsulation, with validation) -----
    public Long getId() { return id; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }

    public double getBaseRatePerDay() { return baseRatePerDay; }
    public void setBaseRatePerDay(double baseRatePerDay) {
        if (baseRatePerDay <= 0) {
            throw new IllegalArgumentException("Rate per day must be greater than 0");
        }
        this.baseRatePerDay = baseRatePerDay;
    }

    @Override
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
