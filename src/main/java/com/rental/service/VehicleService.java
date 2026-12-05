package com.rental.service;

import com.rental.exception.DuplicateResourceException;
import com.rental.exception.InvalidInputException;
import com.rental.exception.ResourceNotFoundException;
import com.rental.model.Vehicle;
import com.rental.model.VehicleFactory;
import com.rental.model.VehicleRequest;
import com.rental.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> getAll(String type) {
        List<Vehicle> all = vehicleRepository.findAll();
        if (type == null || type.isBlank() || type.equalsIgnoreCase("ALL")) {
            return all;
        }
        return all.stream().filter(v -> v.getType().equalsIgnoreCase(type)).toList();
    }

    public Vehicle getById(Long id) {
        if (id == null) {
            throw new InvalidInputException("Vehicle id is required");
        }
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle with id " + id + " not found"));
    }

    public Vehicle add(VehicleRequest request) {
        validate(request);

        String reg = request.registrationNumber().trim();
        if (vehicleRepository.existsByRegistrationNumberIgnoreCase(reg)) {
            throw new DuplicateResourceException("A vehicle with registration number " + reg + " already exists");
        }

        try {
            return vehicleRepository.save(VehicleFactory.create(request));
        } catch (IllegalArgumentException e) {      // unknown type, bad rate, ...
            throw new InvalidInputException(e.getMessage());
        }
    }

    /** POLYMORPHISM: the right calculateRent() (Car/Jeep/Bike) runs automatically. */
    public double quote(Long id, int days) {
        if (days < 1) {
            throw new InvalidInputException("Days must be at least 1");
        }
        return getById(id).calculateRent(days);
    }

    private void validate(VehicleRequest r) {
        if (r == null) {
            throw new InvalidInputException("Request body is required");
        }
        if (isBlank(r.type()))               throw new InvalidInputException("Vehicle type is required");
        if (isBlank(r.brand()))              throw new InvalidInputException("Brand is required");
        if (isBlank(r.model()))              throw new InvalidInputException("Model is required");
        if (isBlank(r.registrationNumber())) throw new InvalidInputException("Registration number is required");
        if (r.baseRatePerDay() <= 0)         throw new InvalidInputException("Rate per day must be greater than 0");
        if (r.seats() != null && r.seats() < 1)
            throw new InvalidInputException("Seats must be at least 1");
        if (r.engineCc() != null && r.engineCc() < 50)
            throw new InvalidInputException("Engine capacity must be at least 50 cc");
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
