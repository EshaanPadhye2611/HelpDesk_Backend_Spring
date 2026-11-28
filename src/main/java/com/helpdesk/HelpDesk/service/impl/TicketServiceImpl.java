package com.helpdesk.HelpDesk.service.impl;

import com.helpdesk.HelpDesk.DTO.requests.TicketCreate;
import com.helpdesk.HelpDesk.DTO.responses.DeleteMessage;
import com.helpdesk.HelpDesk.DTO.responses.TicketResponse;
import com.helpdesk.HelpDesk.entity.Role;
import com.helpdesk.HelpDesk.entity.Status;
import com.helpdesk.HelpDesk.entity.Ticket;
import com.helpdesk.HelpDesk.entity.User;
import com.helpdesk.HelpDesk.repository.TicketRepository;
import com.helpdesk.HelpDesk.repository.UserRepository;
import com.helpdesk.HelpDesk.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public TicketServiceImpl(TicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }
    public TicketResponse createTicket(TicketCreate ticket,String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));
        if(user.getRole() == Role.AGENT){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"agent cannot create ticket");
        }
        Ticket ticket1 = new Ticket();
        ticket1.setTitle(ticket.getTitle());
        ticket1.setDescription(ticket.getDescription());
        ticket1.setCreatedBy(user);
        return toResponse(ticketRepository.save(ticket1));
    }
    public DeleteMessage assignTicket(long id, long userId){
        Optional<Ticket> ticket = ticketRepository.findById(id);
        Optional<User> user = userRepository.findById(userId);
        if(user.get().getRole() == Role.USER){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"user cannot be assign to ticket");
        }
        if(ticket.get().getAssignedTo() != null){
            throw new ResponseStatusException(HttpStatus.NOT_ACCEPTABLE,"already ticket has been assigned");
        }
        ticket.get().setStatus(Status.IN_PROGRESS);
        ticket.get().setAssignedTo(user.get());
        ticketRepository.save(ticket.get());
        DeleteMessage d = new DeleteMessage();
                d.setMessage(user.get().getName() + " " + "has been assigned to this issue" + " " + ticket.get().getTitle());
        return d;

    }

    public List<TicketResponse> getTicketsByUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));
        Long id = user.getId();
        return ticketRepository.findByCreatedBy_Id(id)
                .stream()
                .map(this::toResponse)
                .toList();
    }
   public  List<TicketResponse> getTicketByAgent(long assignedToId,String email){
       User user = userRepository.findByEmail(email)
               .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));
               if(user.getId() != assignedToId && user.getRole() != Role.ADMIN){
                   throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Invalid user accessing the ticket");
               }
        return ticketRepository.findByAssignedTo_Id(assignedToId)
                .stream()
                .map(this::toResponse)
                .toList();
   }
  public DeleteMessage changeStatusTicket(long id, Status status) {
      Optional<Ticket> t = ticketRepository.findById(id);
      t.get().setStatus(status);
      if(status == Status.RESOLVED) {
          t.get().setResolvedAt(LocalDateTime.now());
      }
      ticketRepository.save(t.get());

      DeleteMessage d = new DeleteMessage();
      d.setMessage("Status of ticket id" + " " + t.get().getId() + " " + "has been " + " " + t.get().getStatus());
      return d;
  }


    private TicketResponse toResponse(Ticket t) {
        TicketResponse r = new TicketResponse();
        r.setId(t.getId());
        r.setTitle(t.getTitle());
        r.setDescription(t.getDescription());
        r.setStatus(t.getStatus());
        r.setCreatedAt(t.getCreatedAt());
        r.setResolvedAt(t.getResolvedAt());
        r.setCreatedBy(t.getCreatedBy().getName());
        r.setAssignedTo(t.getAssignedTo() != null ? t.getAssignedTo().getName() : null);
        return r;
    }
}
