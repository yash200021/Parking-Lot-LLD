package org.yash.strategies.spotassignmentstrategy;

import org.yash.models.Gate;
import org.yash.models.ParkingSpot;
import org.yash.models.VehicleType;

public interface SpotAssignmentStrategy {
    ParkingSpot assignSpot(VehicleType vehicleType, Gate gate);
}
