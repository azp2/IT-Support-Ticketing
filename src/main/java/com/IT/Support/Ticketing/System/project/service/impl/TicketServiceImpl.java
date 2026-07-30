package com.IT.Support.Ticketing.System.project.service.impl;

import com.IT.Support.Ticketing.System.project.entity.Employee;
import com.IT.Support.Ticketing.System.project.entity.Ticket;
import com.IT.Support.Ticketing.System.project.entity.TicketCategory;
import com.IT.Support.Ticketing.System.project.entity.TicketPriority;
import com.IT.Support.Ticketing.System.project.entity.TicketStatus;
import com.IT.Support.Ticketing.System.project.exception.ResourceNotFoundException;
import com.IT.Support.Ticketing.System.project.repository.EmployeeRepository;
import com.IT.Support.Ticketing.System.project.repository.TicketCategoryRepository;
import com.IT.Support.Ticketing.System.project.repository.TicketRepository;
import com.IT.Support.Ticketing.System.project.service.NotificationService;
import com.IT.Support.Ticketing.System.project.service.TicketService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final EmployeeRepository employeeRepository;
    private final TicketCategoryRepository categoryRepository;
    private final NotificationService notificationService;

    // بدون @Qualifier: يتم حقن التطبيق المعلّم بـ @Primary تلقائيًا (EmailNotificationService)
    public TicketServiceImpl(TicketRepository ticketRepository, EmployeeRepository employeeRepository,
                              TicketCategoryRepository categoryRepository, NotificationService notificationService) {
        this.ticketRepository = ticketRepository;
        this.employeeRepository = employeeRepository;
        this.categoryRepository = categoryRepository;
        this.notificationService = notificationService;
    }

    @Override
    public Ticket createTicket(Ticket ticket, Long employeeId, Long categoryId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));
        TicketCategory category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));

        // قاعدة عمل: لا يمكن لموظف غير نشط (inactive) فتح تذكرة جديدة
        if (!employee.isActive()) {
            throw new RuntimeException("Inactive employee cannot create a new ticket");
        }

        ticket.setEmployee(employee);
        ticket.setCategory(category);

        Ticket saved = ticketRepository.save(ticket);
        notificationService.sendNotification("Ticket #" + saved.getId() + " created by " + employee.getName());
        return saved;
    }

    @Override
    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + id));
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
    public List<Ticket> getMyTickets(String username) {
        // قاعدة عمل: الموظف يشوف تذاكره الشخصية فقط، بالربط عبر username المسجل بحسابه
        Employee employee = employeeRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("No employee record linked to username: " + username));
        return ticketRepository.findByEmployeeId(employee.getId());
    }

    @Override
    public boolean isTicketOwnedByUsername(Long ticketId, String username) {
        Ticket ticket = getTicketById(ticketId);
        return ticket.getEmployee() != null
                && ticket.getEmployee().getUsername() != null
                && ticket.getEmployee().getUsername().equals(username);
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
        if (!ticketRepository.existsById(id)) {
            throw new ResourceNotFoundException("Ticket not found with id: " + id);
        }
        ticketRepository.deleteById(id);
    }
}