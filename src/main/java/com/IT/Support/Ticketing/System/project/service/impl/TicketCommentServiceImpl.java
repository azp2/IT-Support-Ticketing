package com.IT.Support.Ticketing.System.project.service.impl;

import com.IT.Support.Ticketing.System.project.entity.Ticket;
import com.IT.Support.Ticketing.System.project.entity.TicketComment;
import com.IT.Support.Ticketing.System.project.exception.ResourceNotFoundException;
import com.IT.Support.Ticketing.System.project.repository.TicketCommentRepository;
import com.IT.Support.Ticketing.System.project.repository.TicketRepository;
import com.IT.Support.Ticketing.System.project.service.NotificationService;
import com.IT.Support.Ticketing.System.project.service.TicketCommentService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketCommentServiceImpl implements TicketCommentService {

    private final TicketCommentRepository commentRepository;
    private final TicketRepository ticketRepository;
    private final NotificationService notificationService;

    // نستخدم @Qualifier هنا لحقن تطبيق SMS تحديدًا (بينما TicketServiceImpl يحقن التطبيق الافتراضي @Primary وهو الإيميل)
    public TicketCommentServiceImpl(TicketCommentRepository commentRepository,
                                     TicketRepository ticketRepository,
                                     @Qualifier("smsNotification") NotificationService notificationService) {
        this.commentRepository = commentRepository;
        this.ticketRepository = ticketRepository;
        this.notificationService = notificationService;
    }

    @Override
    public TicketComment addComment(Long ticketId, TicketComment comment, String authorName) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + ticketId));
        
        comment.setTicket(ticket);
        comment.setAuthorName(authorName);
        TicketComment saved = commentRepository.save(comment);
        notificationService.sendNotification("New comment on ticket #" + ticketId + " by " + authorName);
        return saved;
    }

    @Override
    public List<TicketComment> getCommentsByTicketId(Long ticketId) {
        return commentRepository.findByTicketId(ticketId);
    }
}