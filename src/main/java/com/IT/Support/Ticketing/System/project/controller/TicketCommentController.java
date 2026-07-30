package com.IT.Support.Ticketing.System.project.controller;

import com.IT.Support.Ticketing.System.project.entity.TicketComment;
import com.IT.Support.Ticketing.System.project.service.TicketCommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets/{ticketId}/comments")
public class TicketCommentController {

    private final TicketCommentService commentService;

    public TicketCommentController(TicketCommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public ResponseEntity<List<TicketComment>> getCommentsByTicketId(@PathVariable Long ticketId) {
        return ResponseEntity.ok(commentService.getCommentsByTicketId(ticketId));
    }

    @PostMapping
    public ResponseEntity<TicketComment> addComment(@PathVariable Long ticketId, 
                                                    @RequestParam(defaultValue = "Anonymous") String authorName,
                                                    @Valid @RequestBody TicketComment comment) {
        return new ResponseEntity<>(commentService.addComment(ticketId, comment, authorName), HttpStatus.CREATED);
    }
}