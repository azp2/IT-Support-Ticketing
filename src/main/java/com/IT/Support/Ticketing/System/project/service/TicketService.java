package com.IT.Support.Ticketing.System.project.service;

import com.IT.Support.Ticketing.System.project.entity.Ticket;
import com.IT.Support.Ticketing.System.project.entity.TicketStatus;
import com.IT.Support.Ticketing.System.project.entity.TicketPriority;
import java.util.List;

public interface TicketService {
    Ticket createTicket(Ticket ticket, Long employeeId, Long categoryId);
    Ticket getTicketById(Long id);
    List<Ticket> getAllTickets();
    List<Ticket> getTicketsByEmployeeId(Long employeeId);
    List<Ticket> getMyTickets(String username);
    boolean isTicketOwnedByUsername(Long ticketId, String username);
    List<Ticket> getTicketsByStatus(TicketStatus status);
    List<Ticket> getTicketsByPriority(TicketPriority priority);
    Ticket updateTicket(Long id, Ticket ticketDetails);
    void deleteTicket(Long id);
}