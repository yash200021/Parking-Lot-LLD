package org.yash.controllers;

import org.yash.dtos.IssueTicketRequestDto;
import org.yash.dtos.IssueTicketResponseDto;
import org.yash.dtos.ResponseStatus;
import org.yash.models.Ticket;
import org.yash.services.TicketService;

public class TicketController {
    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public IssueTicketResponseDto issueTicket(IssueTicketRequestDto requestDto) {
        IssueTicketResponseDto responseDto = new IssueTicketResponseDto();
        try {
            Ticket ticket = ticketService.issueTicket(requestDto.getId(),
                                            requestDto.getVehicleNumber(),
                                            requestDto.getVehicleType(),
                                            requestDto.getOwnerName());

            responseDto.setTicket(ticket);
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e){
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
        }
        return responseDto;
    }
}
