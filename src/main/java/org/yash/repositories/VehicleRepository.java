package org.yash.repositories;

import org.yash.models.Vehicle;

import java.util.Optional;

public interface VehicleRepository {
    Vehicle save(Vehicle vehicle);
    Optional<Vehicle> findByVehicleNumber(String vehicleNumber);
    Optional<Vehicle> findById(Long vehicleId);
}
