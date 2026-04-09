package org.yash.repositories;

import org.yash.models.Gate;

import java.util.Optional;

public interface GateRepository {
    Gate save(Gate gate);
    Optional<Gate> findById(Long gateId);
}
