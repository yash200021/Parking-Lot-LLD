package org.yash.repositories;

import org.yash.models.Gate;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class GateRepositoryImpl implements GateRepository {
    private Map<Long, Gate> gates;
    private long id;

    public GateRepositoryImpl() {
        gates = new HashMap<>();
        id = 0;
    }

    public Gate save(Gate gate) {
        //Update + Insert ==> Upsert
        if(gate.getId() == 0){
            gate.setId(++id);
            gates.put(id, gate);
            return gate;
        }
        gates.put(gate.getId(), gate);
        return gate;
    }

    public Optional<Gate> findById(Long gateId) {
        return Optional.of(gates.get(gateId));
    }
}
