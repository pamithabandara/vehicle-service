package com.example.vehicleservice.repository;

import com.example.vehicleservice.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // 1. Find all vehicles by service year
    List<Vehicle> findByServiceYear(String serviceYear);

    // 2. Find vehicle type by ID
    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.id = :id")
    String findVehicleTypeById(@Param("id") Long id);

    // 3. Delete all vehicles by service year
    void deleteByServiceYear(String serviceYear);
}

