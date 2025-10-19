package com.example.vehicleservice.controller;

import com.example.vehicleservice.model.Vehicle;
import com.example.vehicleservice.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*") // Enable CORS for all origins
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // Add new vehicle
    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.addVehicle(vehicle);
    }

    // Get all vehicles
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    // 1. Get all vehicles serviced in a specific year
    @GetMapping("/year/{year}")
    public List<Vehicle> getVehiclesByYear(@PathVariable String year) {
        return vehicleService.getVehiclesByServiceYear(year);
    }

    // 2. Get vehicle type by service ID

    @GetMapping("/type/{id}")
    public String getVehicleType(@PathVariable Long id) {
        String type = vehicleService.getVehicleTypeById(id);
        if (type == null) {
            throw new RuntimeException("Vehicle not found for ID: " + id);
        }
        return type;
    }

    // 3. Delete all vehicles for a specific year
    @DeleteMapping("/year/{year}")
    public String deleteVehiclesByYear(@PathVariable String year) {
        vehicleService.deleteVehiclesByYear(year);
        return "All vehicles serviced in year " + year + " have been deleted successfully.";
    }
}


