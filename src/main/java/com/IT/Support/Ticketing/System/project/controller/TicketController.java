package com.IT.Support.Ticketing.System.project.controller;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.IT.Support.Ticketing.System.project.dto.TicketRequestDTO;
import com.IT.Support.Ticketing.System.project.entity.Ticket;
import com.IT.Support.Ticketing.System.project.entity.TicketStatus;
import com.IT.Support.Ticketing.System.project.service.TicketService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(String.class, new StringTrimmerEditor(true));
    }

    private boolean isPrivileged(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(a -> a.equals("ROLE_ADMIN") || a.equals("ROLE_SUPPORT_AGENT"));
    }

    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets(@RequestParam(required = false, defaultValue = "false") boolean sortDesc,
                                                        Authentication authentication) {
        // قاعدة عمل: EMPLOYEE يشوف تذاكره فقط، بينما ADMIN/SUPPORT_AGENT يشوفون كل التذاكر
        List<Ticket> tickets = isPrivileged(authentication)
                ? ticketService.getAllTickets()
                : ticketService.getMyTickets(authentication.getName());

        if (sortDesc) {
            tickets = tickets.stream()
                    .sorted(Comparator.comparing(Ticket::getCreatedAt).reversed())
                    .collect(Collectors.toList());
        }
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/my")
    public ResponseEntity<List<Ticket>> getMyTickets(Authentication authentication) {
        return ResponseEntity.ok(ticketService.getMyTickets(authentication.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable Long id, Authentication authentication) {
        if (!isPrivileged(authentication) && !ticketService.isTicketOwnedByUsername(id, authentication.getName())) {
            throw new AccessDeniedException("You are only allowed to view your own tickets");
        }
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

    @PreAuthorize("hasAnyRole('ADMIN','SUPPORT_AGENT')")
    @PutMapping("/{id}")
    public ResponseEntity<Ticket> updateTicket(@PathVariable Long id, @Valid @RequestBody Ticket ticket) {
        return ResponseEntity.ok(ticketService.updateTicket(id, ticket));
    }

    @PreAuthorize("hasAnyRole('ADMIN','SUPPORT_AGENT')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<Ticket> updateTicketStatus(@PathVariable Long id, @RequestParam TicketStatus status) {
        Ticket existingTicket = ticketService.getTicketById(id);
        existingTicket.setStatus(status);
        return ResponseEntity.ok(ticketService.updateTicket(id, existingTicket));
    }

    @PreAuthorize("hasAnyRole('ADMIN','SUPPORT_AGENT')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }
}