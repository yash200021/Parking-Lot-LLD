package org.yash.repositories;

import org.yash.models.Ticket;

public interface TicketRepository {
    Ticket save(Ticket ticket);
}
