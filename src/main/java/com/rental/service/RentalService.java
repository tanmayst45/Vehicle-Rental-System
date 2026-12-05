package com.rental.service;

import com.rental.exception.InvalidInputException;
import com.rental.exception.ResourceNotFoundException;
import com.rental.exception.VehicleNotAvailableException;
import com.rental.model.RentRequest;
import com.rental.model.Rental;
import com.rental.model.Vehicle;
import com.rental.repository.RentalRepository;
import com.rental.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final VehicleRepository vehicleRepository;
    private final VehicleService vehicleService;

    public RentalService(RentalRepository rentalRepository,
                         VehicleRepository vehicleRepository,
                         VehicleService vehicleService) {
        this.rentalRepository = rentalRepository;
        this.vehicleRepository = vehicleRepository;
        this.vehicleService = vehicleService;
    }

    public List<Rental> getAll() {
        return rentalRepository.findAll();
    }

    /** @Transactional: if anything fails halfway, the database changes are rolled back. */
    @Transactional
    public Rental rent(RentRequest req) {
        if (req == null) {
            throw new InvalidInputException("Request body is required");
        }
        if (req.customerName() == null || req.customerName().isBlank()) {
            throw new InvalidInputException("Customer name is required");
        }
        if (req.customerPhone() == null || !req.customerPhone().trim().matches("[0-9+ ]{8,15}")) {
            throw new InvalidInputException("Enter a valid phone number (8-15 digits)");
        }
        if (req.days() < 1 || req.days() > 365) {
            throw new InvalidInputException("Days must be between 1 and 365");
        }

        Vehicle vehicle = vehicleService.getById(req.vehicleId());
        if (!vehicle.isAvailable()) {
            throw new VehicleNotAvailableException(vehicle.getBrand() + " " + vehicle.getModel());
        }

        double total = vehicle.calculateRent(req.days());   // polymorphic call
        vehicle.setAvailable(false);
        vehicleRepository.save(vehicle);

        return rentalRepository.save(new Rental(
                req.customerName().trim(), req.customerPhone().trim(), vehicle, req.days(), total));
    }

    @Transactional
    public Rental returnVehicle(Long rentalId) {
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new ResourceNotFoundException("Rental with id " + rentalId + " not found"));
        if (rental.isReturned()) {
            throw new InvalidInputException("This vehicle has already been returned");
        }
        rental.setReturned(true);
        Vehicle vehicle = rental.getVehicle();
        vehicle.setAvailable(true);
        vehicleRepository.save(vehicle);
        return rentalRepository.save(rental);
    }
}
