package com.rental.model;

/**
 * ABSTRACTION (interface): anything that can be rented must
 * tell whether it is available and how much a rental costs.
 */
public interface Rentable {
    boolean isAvailable();
    double calculateRent(int days);
}
