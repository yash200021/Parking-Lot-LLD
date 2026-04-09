package org.yash.repositories;

import org.yash.models.Ticket;

import java.util.HashMap;
import java.util.Map;

public class TicketRepositoryImpl implements TicketRepository {
    private final Map<Long, Ticket> ticketMap;
    private long id;

    public  TicketRepositoryImpl() {
        this.ticketMap = new HashMap<>();
        this.id = 0;
    }

    @Override
    public Ticket save(Ticket ticket) {
        ticket.setId(++id);
        ticketMap.put(ticket.getId(), ticket);
        return ticket;
    }
}
