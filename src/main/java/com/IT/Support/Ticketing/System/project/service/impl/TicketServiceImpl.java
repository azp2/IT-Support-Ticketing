package com.IT.Support.Ticketing.System.project.service.impl;

import com.IT.Support.Ticketing.System.project.entity.Employee;
import com.IT.Support.Ticketing.System.project.entity.Ticket;
import com.IT.Support.Ticketing.System.project.entity.TicketCategory;
import com.IT.Support.Ticketing.System.project.entity.TicketPriority;
import com.IT.Support.Ticketing.System.project.entity.TicketStatus;
import com.IT.Support.Ticketing.System.project.repository.EmployeeRepository;
import com.IT.Support.Ticketing.System.project.repository.TicketCategoryRepository;
import com.IT.Support.Ticketing.System.project.repository.TicketRepository;
import com.IT.Support.Ticketing.System.project.service.TicketService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final EmployeeRepository employeeRepository;
    private final TicketCategoryRepository categoryRepository;

    public TicketServiceImpl(TicketRepository ticketRepository, EmployeeRepository employeeRepository, TicketCategoryRepository categoryRepository) {
        this.ticketRepository = ticketRepository;
        this.employeeRepository = employeeRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Ticket createTicket(Ticket ticket, Long employeeId, Long categoryId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        TicketCategory category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        ticket.setEmployee(employee);
        ticket.setCategory(category);
        
        return ticketRepository.save(ticket);
    }

    @Override
    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    @Override
    public List<Ticket> getTicketsByEmployeeId(Long employeeId) {
        return ticketRepository.findByEmployeeId(employeeId);
    }

    @Override
    public List<Ticket> getTicketsByStatus(TicketStatus status) {
        return ticketRepository.findByStatus(status);
    }

    @Override
    public List<Ticket> getTicketsByPriority(TicketPriority priority) {
        return ticketRepository.findByPriority(priority);
    }

    @Override
    public Ticket updateTicket(Long id, Ticket ticketDetails) {
        Ticket existing = getTicketById(id);
        existing.setTitle(ticketDetails.getTitle());
        existing.setDescription(ticketDetails.getDescription());
        if(ticketDetails.getStatus() != null) {
            existing.setStatus(ticketDetails.getStatus());
        }
        if(ticketDetails.getPriority() != null) {
            existing.setStatus(ticketDetails.getStatus());
            existing.setPriority(ticketDetails.getPriority());
        }
        return ticketRepository.save(existing);
    }

    @Override
    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }
}