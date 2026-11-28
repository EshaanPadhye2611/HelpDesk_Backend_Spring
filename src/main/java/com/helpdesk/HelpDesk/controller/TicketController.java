package com.helpdesk.HelpDesk.controller;

import com.helpdesk.HelpDesk.DTO.requests.TicketCreate;
import com.helpdesk.HelpDesk.DTO.responses.DeleteMessage;
import com.helpdesk.HelpDesk.DTO.responses.TicketResponse;
import com.helpdesk.HelpDesk.entity.Status;
import com.helpdesk.HelpDesk.entity.Ticket;
import com.helpdesk.HelpDesk.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/createTicket")
    ResponseEntity<TicketResponse> createTicket(@Valid @RequestBody TicketCreate ticket , Authentication authentication){
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketService.createTicket(ticket, authentication.getName()));
    }

    @PostMapping("/assignUser/{ticketId}/{userId}")
    ResponseEntity<DeleteMessage> assignTicket(@PathVariable long ticketId, @PathVariable long userId){
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketService.assignTicket(ticketId,userId));
    }

    @GetMapping("/viewTicket")
    public ResponseEntity<List<TicketResponse>> viewTicket(Authentication authentication) {
        return ResponseEntity.ok(ticketService.getTicketsByUser(authentication.getName()));
    }

    @GetMapping("/viewTicketAssign/{assignedToId}")
    public ResponseEntity<List<TicketResponse>> viewTicketAssign(@PathVariable long assignedToId, Authentication authentication) {
        return ResponseEntity.ok(ticketService.getTicketByAgent(assignedToId,authentication.getName()));
    }

    @PatchMapping("/updateStatus/{id}")
    public ResponseEntity<DeleteMessage> updateStatus(@PathVariable long id, @RequestBody Status status){
        return ResponseEntity.ok(ticketService.changeStatusTicket(id,status));
    }

}
