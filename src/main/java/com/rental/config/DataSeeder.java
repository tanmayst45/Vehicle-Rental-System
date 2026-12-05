package com.rental.config;

import com.rental.model.Bike;
import com.rental.model.Car;
import com.rental.model.Jeep;
import com.rental.model.Vehicle;
import com.rental.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/** Adds a few sample vehicles the first time the app starts. */
@Component
public class DataSeeder implements CommandLineRunner {

    private final VehicleRepository repo;

    public DataSeeder(VehicleRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return;

        // POLYMORPHISM: one list holding different kinds of vehicles
        List<Vehicle> vehicles = List.of(
                new Car("Maruti", "Swift", "KA01AB1234", 1500, 5),
                new Car("Hyundai", "Creta", "KA02CD5678", 2500, 5),
                new Car("Toyota", "Innova", "KA03EF9012", 3200, 7),
                new Jeep("Mahindra", "Thar", "KA04GH3456", 3500, true),
                new Jeep("Force", "Gurkha", "KA05IJ7890", 3800, true),
                new Bike("Royal Enfield", "Classic 350", "KA06KL1111", 800, 350),
                new Bike("Honda", "Activa", "KA07MN2222", 400, 110),
                new Bike("Yamaha", "R15", "KA08OP3333", 900, 155)
        );
        repo.saveAll(vehicles);
    }
}
