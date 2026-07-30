package com.IT.Support.Ticketing.System.project.service;

import com.IT.Support.Ticketing.System.project.entity.TicketComment;
import java.util.List;

public interface TicketCommentService {
    TicketComment addComment(Long ticketId, TicketComment comment, String authorName);
    List<TicketComment> getCommentsByTicketId(Long ticketId);
}