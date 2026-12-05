package com.rental.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/** A booking: which customer rented which vehicle, for how long, and the bill. */
@Entity
@Table(name = "rentals")
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String customerPhone;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    private int days;
    private double totalAmount;
    private LocalDate rentedOn;
    private boolean returned;

    protected Rental() { }

    public Rental(String customerName, String customerPhone, Vehicle vehicle, int days, double totalAmount) {
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.vehicle = vehicle;
        this.days = days;
        this.totalAmount = totalAmount;
        this.rentedOn = LocalDate.now();
        this.returned = false;
    }

    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getCustomerPhone() { return customerPhone; }
    public Vehicle getVehicle() { return vehicle; }
    public int getDays() { return days; }
    public double getTotalAmount() { return totalAmount; }
    public LocalDate getRentedOn() { return rentedOn; }
    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }
}
