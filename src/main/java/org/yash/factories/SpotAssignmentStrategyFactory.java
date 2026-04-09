package org.yash.factories;

import org.yash.models.ParkingSpotAssignmentStrategyType;
import org.yash.strategies.spotassignmentstrategy.CheapestSpotAssignmentStrategy;
import org.yash.strategies.spotassignmentstrategy.NearToElevatorParkingSpotAssignmentStrategy;
import org.yash.strategies.spotassignmentstrategy.RandomSpotAssignmentStrategy;
import org.yash.strategies.spotassignmentstrategy.SpotAssignmentStrategy;

public class SpotAssignmentStrategyFactory {
    public static SpotAssignmentStrategy getSpotAssignmentStrategy(ParkingSpotAssignmentStrategyType
                                                                    parkingSpotAssignmentStrategyType) {
        if(parkingSpotAssignmentStrategyType.equals(ParkingSpotAssignmentStrategyType.CHEAPEST)){
            return new CheapestSpotAssignmentStrategy();
        } else if(parkingSpotAssignmentStrategyType.equals(ParkingSpotAssignmentStrategyType.NEAREST_TO_ELEVATOR)) {
            return new NearToElevatorParkingSpotAssignmentStrategy();
        } else if(parkingSpotAssignmentStrategyType.equals(ParkingSpotAssignmentStrategyType.RANDOM)) {
            return new RandomSpotAssignmentStrategy();
        }
        return null;
    }
}
