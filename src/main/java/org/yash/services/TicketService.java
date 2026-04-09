package org.yash.services;

import org.yash.exceptions.GateNotFoundException;
import org.yash.exceptions.ParkingSpotNotAvailableException;
import org.yash.models.Ticket;
import org.yash.models.VehicleType;
import org.yash.repositories.GateRepository;

public interface TicketService {

    Ticket issueTicket(Long gateId,
                       String vehicleNumber,
                       VehicleType vehicleType,
                       String ownerName) throws GateNotFoundException, ParkingSpotNotAvailableException;
}
