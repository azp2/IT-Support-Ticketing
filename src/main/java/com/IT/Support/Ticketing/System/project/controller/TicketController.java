package com.IT.Support.Ticketing.System.project.controller;

import com.IT.Support.Ticketing.System.project.dto.TicketRequestDTO;
import com.IT.Support.Ticketing.System.project.entity.Ticket;
import com.IT.Support.Ticketing.System.project.entity.TicketStatus;
import com.IT.Support.Ticketing.System.project.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets(@RequestParam(required = false, defaultValue = "false") boolean sortDesc) {
        List<Ticket> tickets = ticketService.getAllTickets();
        if (sortDesc) {
            tickets = tickets.stream()
                    .sorted(Comparator.comparing(Ticket::getCreatedAt).reversed())
                    .collect(Collectors.toList());
        }
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable Long id) {
        return ResponseEntity.ok(ticketService.getTicketById(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Ticket>> getTicketsByStatus(@PathVariable TicketStatus status) {
        return ResponseEntity.ok(ticketService.getTicketsByStatus(status));
    }

    @PostMapping
    public ResponseEntity<Ticket> createTicket(@Valid @RequestBody TicketRequestDTO ticketDTO) {
        Ticket ticket = new Ticket();
        ticket.setTitle(ticketDTO.getTitle());
        ticket.setDescription(ticketDTO.getDescription());
        ticket.setPriority(ticketDTO.getPriority());

        Ticket createdTicket = ticketService.createTicket(ticket, ticketDTO.getEmployeeId(), ticketDTO.getCategoryId());
        return new ResponseEntity<>(createdTicket, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ticket> updateTicket(@PathVariable Long id, @Valid @RequestBody Ticket ticket) {
        return ResponseEntity.ok(ticketService.updateTicket(id, ticket));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Ticket> updateTicketStatus(@PathVariable Long id, @RequestParam TicketStatus status) {
        Ticket existingTicket = ticketService.getTicketById(id);
        existingTicket.setStatus(status);
        return ResponseEntity.ok(ticketService.updateTicket(id, existingTicket));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }
}