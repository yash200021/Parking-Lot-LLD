package org.yash;

import org.yash.controllers.TicketController;
import org.yash.dtos.IssueTicketRequestDto;
import org.yash.dtos.IssueTicketResponseDto;
import org.yash.models.VehicleType;
import org.yash.repositories.*;
import org.yash.services.TicketService;
import org.yash.services.TicketServiceImpl;

public class Client {
    public static void main(String[] args) {

        GateRepository gateRepository = new GateRepositoryImpl();
        VehicleRepository vehicleRepository = new VehicleRepositoryImpl();
        ParkingLotRepository parkingLotRepository = new ParkingLotRepositoryImpl();
        TicketRepository ticketRepository = new TicketRepositoryImpl();

        TicketService ticketService = new TicketServiceImpl(gateRepository,
                                            vehicleRepository,
                                            parkingLotRepository,
                                            ticketRepository);

        TicketController ticketController = new TicketController(ticketService);
        IssueTicketResponseDto isd = ticketController.issueTicket(new IssueTicketRequestDto(
                1L,
                "01 BH 0011 RY",
                VehicleType.MEDIUM,
                "Yash and Pawan"
        ));

    }
}