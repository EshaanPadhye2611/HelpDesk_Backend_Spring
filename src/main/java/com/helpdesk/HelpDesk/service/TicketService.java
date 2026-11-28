package com.helpdesk.HelpDesk.service;

import com.helpdesk.HelpDesk.DTO.requests.TicketCreate;
import com.helpdesk.HelpDesk.DTO.responses.DeleteMessage;
import com.helpdesk.HelpDesk.DTO.responses.TicketResponse;
import com.helpdesk.HelpDesk.entity.Status;
import com.helpdesk.HelpDesk.entity.Ticket;

import java.util.List;

public interface TicketService {

    TicketResponse createTicket(TicketCreate ticket,String email);

    DeleteMessage assignTicket(long id, long userId);

    List<TicketResponse> getTicketsByUser(String email);

    List<TicketResponse> getTicketByAgent(long assignedToId,String email);

    DeleteMessage changeStatusTicket(long id, Status status);

}
