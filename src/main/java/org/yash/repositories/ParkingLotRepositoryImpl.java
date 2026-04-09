package org.yash.repositories;

import org.yash.models.ParkingLot;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ParkingLotRepositoryImpl implements ParkingLotRepository {

    private final Map<Long, ParkingLot> parkingLots;

    public ParkingLotRepositoryImpl() {
        this.parkingLots =  new HashMap<>();
    }

    @Override
    public Optional<ParkingLot> findByGateId(Long gateId) {
        return Optional.of(parkingLots.get(gateId));
    }
}
