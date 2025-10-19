package com.example.vehicleservice.service;

import com.example.vehicleservice.model.Vehicle;
import com.example.vehicleservice.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    // Add new vehicle
    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    // 1. Get all vehicles by year
    public List<Vehicle> getVehiclesByServiceYear(String year) {
        return vehicleRepository.findByServiceYear(year);
    }

    // 2. Get vehicle type by ID
    public String getVehicleTypeById(Long id) {
        return vehicleRepository.findVehicleTypeById(id);
    }

    // 3. Delete vehicles by year
    @Transactional  // Ensure delete happens within a transaction
    public void deleteVehiclesByYear(String year) {
        vehicleRepository.deleteByServiceYear(year);
    }

    // Optional: get all vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }
}

