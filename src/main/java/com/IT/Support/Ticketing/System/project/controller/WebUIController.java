package com.IT.Support.Ticketing.System.project.controller;

import com.IT.Support.Ticketing.System.project.service.TicketService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ui/tickets")
public class WebUIController {

    private final TicketService ticketService;

    public WebUIController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    
    @GetMapping
    public String viewTicketsList(Model model) {
        model.addAttribute("tickets", ticketService.getAllTickets());
        return "tickets"; 
    }

    @GetMapping("/new")
    public String viewAddTicketForm(Model model) {
        return "add-ticket"; 
    }
}