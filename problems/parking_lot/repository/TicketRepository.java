package repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import domain.Ticket;

public class TicketRepository {
    private Map<UUID, Ticket> tickets = new ConcurrentHashMap<>();

    public Ticket save(Ticket ticket) {
        tickets.put(ticket.getId(), ticket);
        return ticket;
    }

    public Optional<Ticket> findById(UUID ticketId) {
        return Optional.ofNullable(tickets.get(ticketId));
    }

    public void deactivateTicket(UUID ticketId) {
        Ticket ticket = tickets.get(ticketId);
        ticket.deactivate();
        tickets.put(ticket.getId(), ticket);
    }

}