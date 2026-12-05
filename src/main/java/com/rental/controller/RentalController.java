package com.rental.controller;

import com.rental.model.RentRequest;
import com.rental.model.Rental;
import com.rental.service.RentalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @GetMapping
    public List<Rental> list() {
        return rentalService.getAll();
    }

    @PostMapping
    public Rental rent(@RequestBody RentRequest request) {
        return rentalService.rent(request);
    }

    @PutMapping("/{id}/return")
    public Rental returnVehicle(@PathVariable Long id) {
        return rentalService.returnVehicle(id);
    }
}
