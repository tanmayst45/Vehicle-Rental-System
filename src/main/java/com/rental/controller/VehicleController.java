package com.rental.controller;

import com.rental.model.Vehicle;
import com.rental.model.VehicleRequest;
import com.rental.service.VehicleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public List<Vehicle> list(@RequestParam(required = false) String type) {
        return vehicleService.getAll(type);
    }

    @PostMapping
    public Vehicle add(@RequestBody VehicleRequest request) {
        return vehicleService.add(request);
    }

    @GetMapping("/{id}/quote")
    public Map<String, Object> quote(@PathVariable Long id, @RequestParam int days) {
        return Map.of("days", days, "total", vehicleService.quote(id, days));
    }
}
