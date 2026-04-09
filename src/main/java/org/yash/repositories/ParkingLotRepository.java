package org.yash.repositories;

import org.yash.models.ParkingLot;

import java.util.Optional;

public interface ParkingLotRepository {
    Optional<ParkingLot> findByGateId(Long gateId);
}
