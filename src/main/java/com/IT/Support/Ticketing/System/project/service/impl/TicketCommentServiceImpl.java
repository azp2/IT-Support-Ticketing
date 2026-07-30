package com.IT.Support.Ticketing.System.project.service.impl;

import com.IT.Support.Ticketing.System.project.entity.Ticket;
import com.IT.Support.Ticketing.System.project.entity.TicketComment;
import com.IT.Support.Ticketing.System.project.repository.TicketCommentRepository;
import com.IT.Support.Ticketing.System.project.repository.TicketRepository;
import com.IT.Support.Ticketing.System.project.service.TicketCommentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketCommentServiceImpl implements TicketCommentService {

    private final TicketCommentRepository commentRepository;
    private final TicketRepository ticketRepository;

    public TicketCommentServiceImpl(TicketCommentRepository commentRepository, TicketRepository ticketRepository) {
        this.commentRepository = commentRepository;
        this.ticketRepository = ticketRepository;
    }

    @Override
    public TicketComment addComment(Long ticketId, TicketComment comment, String authorName) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        
        comment.setTicket(ticket);
        comment.setAuthorName(authorName);
        return commentRepository.save(comment);
    }

    @Override
    public List<TicketComment> getCommentsByTicketId(Long ticketId) {
        return commentRepository.findByTicketId(ticketId);
    }
}