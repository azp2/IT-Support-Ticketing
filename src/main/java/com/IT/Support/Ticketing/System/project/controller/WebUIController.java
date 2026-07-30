package com.IT.Support.Ticketing.System.project.controller;

import com.IT.Support.Ticketing.System.project.entity.Ticket;
import com.IT.Support.Ticketing.System.project.entity.TicketPriority;
import com.IT.Support.Ticketing.System.project.service.TicketCategoryService;
import com.IT.Support.Ticketing.System.project.service.EmployeeService;
import com.IT.Support.Ticketing.System.project.service.TicketService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/ui/tickets")
public class WebUIController {

    private final TicketService ticketService;
    private final TicketCategoryService categoryService;
    private final EmployeeService employeeService;

    public WebUIController(TicketService ticketService, TicketCategoryService categoryService, EmployeeService employeeService) {
        this.ticketService = ticketService;
        this.categoryService = categoryService;
        this.employeeService = employeeService;
    }

    
    @GetMapping
    public String viewTicketsList(Model model) {
        model.addAttribute("tickets", ticketService.getAllTickets());
        return "tickets"; 
    }

    @GetMapping("/new")
    public String viewAddTicketForm(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "add-ticket"; 
    }

    // كانت الفورم بدون action/method فعلي؛ هذا الـ endpoint يستقبل بيانات الفورم فعلًا وينشئ التذكرة
    @PostMapping("/new")
    public String submitAddTicketForm(@RequestParam String title,
                                       @RequestParam String description,
                                       @RequestParam TicketPriority priority,
                                       @RequestParam Long employeeId,
                                       @RequestParam Long categoryId) {
        Ticket ticket = new Ticket();
        ticket.setTitle(title);
        ticket.setDescription(description);
        ticket.setPriority(priority);
        ticketService.createTicket(ticket, employeeId, categoryId);
        return "redirect:/ui/tickets";
    }
}