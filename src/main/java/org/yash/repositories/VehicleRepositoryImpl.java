package org.yash.repositories;

import org.yash.models.Vehicle;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class VehicleRepositoryImpl implements VehicleRepository {
    private final Map<Long, Vehicle> vehicleMap;
    private final Map<String, Vehicle> vehicleNumberVehicleMap;
    private long id;

    public VehicleRepositoryImpl() {
        this.vehicleMap = new HashMap<>();
        this.vehicleNumberVehicleMap = new HashMap<>();
        this.id = 0;
    }

    public Vehicle save(Vehicle vehicle) {
        if(vehicle.getId() == 0){
            vehicle.setId(++id);
        }
        vehicleMap.put(vehicle.getId(), vehicle);
        return vehicle;
    }

    public Optional<Vehicle> findByVehicleNumber(String vehicleNumber) {
        return Optional.of(vehicleNumberVehicleMap.get(vehicleNumber));
    }

    public Optional<Vehicle> findById(Long vehicleId) {
        return Optional.of(vehicleMap.get(vehicleId));
    }
}
