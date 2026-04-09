package org.yash.services;

import org.yash.exceptions.GateNotFoundException;
import org.yash.exceptions.ParkingSpotNotAvailableException;
import org.yash.factories.SpotAssignmentStrategyFactory;
import org.yash.models.*;
import org.yash.repositories.GateRepository;
import org.yash.repositories.ParkingLotRepository;
import org.yash.repositories.TicketRepository;
import org.yash.repositories.VehicleRepository;
import org.yash.strategies.spotassignmentstrategy.SpotAssignmentStrategy;

import java.time.LocalDateTime;
import java.util.Optional;

public class TicketServiceImpl implements TicketService {
    private final GateRepository gateRepository;
    private final VehicleRepository vehicleRepository;
    private final ParkingLotRepository parkingLotRepository;
    private final TicketRepository ticketRepository;

    public TicketServiceImpl(GateRepository gateRepository,
                             VehicleRepository vehicleRepository,
                             SpotAssignmentStrategy spotAssignmentStrategy,
                             ParkingLotRepository parkingLotRepository,
                             TicketRepository ticketRepository) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.ticketRepository = ticketRepository;
    }

    public Ticket issueTicket(Long gateId,
                              String vehicleNumber,
                              VehicleType vehicleType,
                              String ownerName) throws GateNotFoundException,
            ParkingSpotNotAvailableException {

        Ticket ticket = new Ticket();
        ticket.setEntryTime(LocalDateTime.now());

        Optional<Gate> optionalGate = gateRepository.findById(gateId);

        if(optionalGate.isEmpty()){
            throw new GateNotFoundException("Gate with gate id: " + gateId + " not found");
        }

        Gate gate = optionalGate.get();
        ticket.setGeneratedAt(gate);

        Optional<Vehicle> optionalVehicle = vehicleRepository.findByVehicleNumber(vehicleNumber);

        Vehicle currentVehicle = null;

        if(optionalVehicle.isEmpty()) {
            Vehicle vehicle = new Vehicle();
            vehicle.setVehicleNumber(vehicleNumber);
            vehicle.setVehicleType(vehicleType);
            vehicle.setOwnerName(ownerName);
            currentVehicle = vehicleRepository.save(vehicle);
        } else {
            currentVehicle = optionalVehicle.get();
        }

        ticket.setVehicle(currentVehicle);

        String ticketNumber = Long.toHexString(System.currentTimeMillis());
        ticket.setTicketNumber(ticketNumber);

        Optional<ParkingLot> optionalParkingLot = parkingLotRepository.findByGateId(gateId);

        if(optionalParkingLot.isEmpty()){
            throw new RuntimeException("No such parking Lot exist");
        }

        ParkingLot pLot = optionalParkingLot.get();

        SpotAssignmentStrategy spotAssignmentStrategy = SpotAssignmentStrategyFactory.
                getSpotAssignmentStrategy(pLot.getSpotAssignmentStrategyType());


        ParkingSpot parkingSpot = spotAssignmentStrategy.assignSpot(vehicleType, gate);

        if(parkingSpot.getParkingSpotStatus().equals(ParkingSpotStatus.NOT_AVAILABLE)){
            throw new ParkingSpotNotAvailableException("No space available for Parking");
        }

        ticket.setParkingSpot(parkingSpot);

        return ticketRepository.save(ticket);
    }
}
